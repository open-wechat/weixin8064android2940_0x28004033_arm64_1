package qc3;

import android.nfc.Tag;
import android.nfc.tech.NfcA;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class c implements d {

    /* renamed from: a, reason: collision with root package name */
    public final NfcA f335529a;

    public c(Tag tag) {
        this.f335529a = NfcA.get(tag);
    }

    public static JSONObject c(Tag tag) throws JSONException {
        NfcA nfcA = NfcA.get(tag);
        if (nfcA == null) {
            m2.s("MicroMsg.ApduEngineNfcA", "lo-nfc-getInfoJsonObject: get nfcA null", null);
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("atqa", rc3.a.a(nfcA.getAtqa()));
        short sak = nfcA.getSak();
        jSONObject.put("sak", rc3.a.a(new byte[]{(byte) ((sak >>> 8) & 255), (byte) (sak & 255)}));
        return jSONObject;
    }

    @Override // qc3.d
    public oc3.c a(oc3.a aVar) throws IOException {
        oc3.c cVar = null;
        NfcA nfcA = this.f335529a;
        if (nfcA == null) {
            m2.e("MicroMsg.ApduEngineNfcA", "[NFC]NfcA is null", null);
            throw new IllegalStateException("NfcA is null");
        }
        connect();
        while (true) {
            oc3.c cVar2 = new oc3.c(nfcA.transceive((byte[]) aVar.f317860d.clone()));
            if (cVar2.f317862d.length == 0) {
                return cVar;
            }
            if (r2.length - 2 < 0) {
                return cVar2;
            }
            if (cVar2.b() == 108) {
                short s16 = (short) (cVar2.f317862d[r2.length - 1] & 255);
                aVar.f317860d[r3.length - 1] = (byte) s16;
            } else {
                if (cVar == null) {
                    cVar = cVar2;
                } else {
                    cVar.a(cVar2);
                }
                if (cVar2.b() != 97) {
                    return cVar;
                }
                if (((short) (cVar2.f317862d[r6.length - 1] & 255)) == 0) {
                    cVar.f317862d[r6.length - 1] = (byte) (-112);
                    return cVar;
                }
                aVar = new oc3.a((byte[]) oc3.b.f317861a.clone());
            }
        }
    }

    @Override // qc3.d
    public boolean b() throws IOException {
        close();
        connect();
        return true;
    }

    @Override // qc3.d
    public void close() throws IOException {
        NfcA nfcA = this.f335529a;
        try {
            if (nfcA.isConnected()) {
                nfcA.close();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ApduEngineNfcA", e16, null, new Object[0]);
        }
    }

    @Override // qc3.d
    public boolean connect() throws IOException {
        NfcA nfcA = this.f335529a;
        try {
            if (nfcA.isConnected()) {
                return true;
            }
            nfcA.connect();
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.ApduEngineNfcA", e16, null, new Object[0]);
            return false;
        }
    }

    @Override // qc3.d
    public boolean isConnected() {
        try {
            return this.f335529a.isConnected();
        } catch (Exception e16) {
            m2.n("MicroMsg.ApduEngineNfcA", e16, null, new Object[0]);
            return false;
        }
    }
}
