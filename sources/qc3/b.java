package qc3;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes9.dex */
public class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final IsoDep f335528a;

    public b(Tag tag) {
        if (tag != null) {
            this.f335528a = IsoDep.get(tag);
        } else {
            m2.e("MicroMsg.ApduEngineIsoDep", "[NFC]tag is null", null);
            throw new IllegalStateException("tag is null");
        }
    }

    @Override // qc3.d
    public oc3.c a(oc3.a aVar) throws IOException {
        oc3.c cVar = null;
        IsoDep isoDep = this.f335528a;
        if (isoDep == null) {
            m2.e("MicroMsg.ApduEngineIsoDep", "[NFC]IsoDep is null", null);
            throw new IllegalStateException("IsoDep is null");
        }
        connect();
        while (true) {
            oc3.c cVar2 = new oc3.c(isoDep.transceive((byte[]) aVar.f317860d.clone()));
            if (cVar2.f317862d.length == 0) {
                return cVar;
            }
            if (r2.length - 2 <= 0) {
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
        IsoDep isoDep = this.f335528a;
        try {
            if (isoDep.isConnected()) {
                isoDep.close();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.ApduEngineIsoDep", e16, null, new Object[0]);
        }
    }

    @Override // qc3.d
    public boolean connect() throws IOException {
        IsoDep isoDep = this.f335528a;
        try {
            if (isoDep.isConnected()) {
                return true;
            }
            isoDep.connect();
            return true;
        } catch (Exception e16) {
            m2.n("MicroMsg.ApduEngineIsoDep", e16, null, new Object[0]);
            return false;
        }
    }

    @Override // qc3.d
    public boolean isConnected() {
        try {
            return this.f335528a.isConnected();
        } catch (Exception e16) {
            m2.n("MicroMsg.ApduEngineIsoDep", e16, null, new Object[0]);
            return false;
        }
    }
}
