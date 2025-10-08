package qc3;

import android.content.Context;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.NfcA;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class a extends pc3.b {

    /* renamed from: e, reason: collision with root package name */
    public static a f335525e;

    /* renamed from: c, reason: collision with root package name */
    public Set f335526c;

    /* renamed from: d, reason: collision with root package name */
    public d f335527d = null;

    public static a c() {
        if (f335525e == null) {
            f335525e = new a();
        }
        return f335525e;
    }

    public int a(Context context) {
        int iD = d(context);
        if (iD != 3 && iD != 2) {
            return iD;
        }
        try {
            d dVar = this.f335527d;
            if (dVar != null && dVar.connect()) {
                if (this.f335527d.isConnected()) {
                    return 3;
                }
            }
            return 2;
        } catch (IOException e16) {
            m2.e("MicroMsg.ApduEngine", "[NFC] IOException : " + e16.toString(), null);
            return 2;
        }
    }

    public boolean b(pc3.a aVar) {
        oc3.a aVar2;
        if (this.f335527d == null) {
            m2.e("MicroMsg.ApduEngine", "[NFC]ApduEngine not ready !", null);
            throw new IllegalStateException("ApduEngine not ready !");
        }
        if (aVar == null || (aVar2 = aVar.f326536f) == null) {
            m2.e("MicroMsg.ApduEngine", "[NFC]apdu is null !", null);
            throw new IllegalArgumentException("apdu is null !");
        }
        StringBuilder sb6 = new StringBuilder("[NFC][");
        String str = aVar.f326535e;
        sb6.append(str);
        sb6.append("] do cmd : ");
        sb6.append(aVar2.toString());
        m2.j("MicroMsg.ApduEngine", sb6.toString(), null);
        oc3.c cVarA = this.f335527d.a(aVar2);
        aVar.f326537g = cVarA;
        int iB = cVarA.b() << 8;
        byte[] bArr = cVarA.f317862d;
        if (((short) (((short) (bArr[bArr.length + (-1)] & 255)) | iB)) == -28672) {
            m2.j("MicroMsg.ApduEngine", "[NFC][" + str + "] result==> OK : " + aVar.f326537g.toString(), null);
            return true;
        }
        m2.e("MicroMsg.ApduEngine", "[NFC][" + str + "] result==> fail : " + aVar.f326537g.toString(), null);
        return false;
    }

    public int d(Context context) {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(context);
        if (defaultAdapter == null) {
            m2.j("MicroMsg.ApduEngine", "[NFC] No nfc chip !", null);
            return 0;
        }
        if (!defaultAdapter.isEnabled()) {
            return 1;
        }
        d dVar = this.f335527d;
        if (dVar == null) {
            return 4;
        }
        if (dVar != null) {
            try {
                if (dVar.isConnected()) {
                    return 3;
                }
            } catch (IOException e16) {
                m2.e("MicroMsg.ApduEngine", "[NFC] IOException : " + e16.toString(), null);
            }
        }
        return 2;
    }

    public boolean e(Tag tag) {
        this.f326538a = tag;
        if (tag != null) {
            this.f326539b = tag.getId();
        }
        this.f335526c = new HashSet();
        for (String str : tag.getTechList()) {
            this.f335526c.add(str);
        }
        try {
            d dVar = this.f335527d;
            if (dVar != null && dVar.isConnected()) {
                this.f335527d.close();
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.ApduEngine", e16, "", new Object[0]);
            m2.e("MicroMsg.ApduEngine", e16.toString(), null);
        }
        if (this.f335526c.contains(IsoDep.class.getName())) {
            this.f335527d = new b(tag);
            return true;
        }
        if (this.f335526c.contains(NfcA.class.getName())) {
            this.f335527d = new c(tag);
            return true;
        }
        m2.j("MicroMsg.ApduEngine", "[NFC]ApduEngine not support this tag", null);
        return false;
    }
}
