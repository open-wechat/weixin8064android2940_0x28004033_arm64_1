package nk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes11.dex */
public class f extends e {

    /* renamed from: p */
    public final kk.d f312438p;

    /* renamed from: q */
    public OutputStream f312439q;

    /* renamed from: r */
    public InputStream f312440r;

    public f(kk.d dVar, int i16, int i17, int i18, String str) {
        super(1);
        Object[] objArr = {str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)};
        int i19 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioFixedConvertProcess", "AudioFixedConvertProcess src:%s, sample:%d, channels:%d, encodeBit:%d", objArr);
        d.a();
        this.f312438p = dVar;
        String strA = uk.a.a(str);
        this.f312435l = strA;
        m2.j("MicroMsg.Mix.AudioFixedConvertProcess", "outFile:%s", strA);
        w6.h(this.f312435l);
        lk.e.c().a(dVar.f290807c);
        try {
            this.f312439q = w6.I(uk.a.b(this.f312435l));
        } catch (FileNotFoundException e16) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e16, "VFSFileOp.openWrite", new Object[0]);
        } catch (Exception e17) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e17, "VFSFileOp.openWrite", new Object[0]);
        }
        try {
            this.f312440r = w6.D(uk.a.b(this.f312435l));
        } catch (FileNotFoundException e18) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e18, "VFSFileOp.openRead", new Object[0]);
        } catch (Exception e19) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e19, "VFSFileOp.openRead", new Object[0]);
        }
        this.f312429f = 44100;
        this.f312430g = 2;
        this.f312431h = 2;
        g(i16, i17, i18);
    }

    @Override // nk.e, nk.k
    public byte[] a(byte[] bArr) throws IOException {
        if (bArr == null) {
            return bArr;
        }
        byte[] bArrA = super.a(bArr);
        OutputStream outputStream = this.f312439q;
        if (outputStream == null) {
            return bArrA;
        }
        if (bArrA == null) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioFixedConvertProcess", "desdata is null", null);
            return null;
        }
        try {
            outputStream.write(bArrA, 0, bArrA.length);
        } catch (Exception e16) {
            int i17 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e16, "write", new Object[0]);
        }
        return bArrA;
    }

    @Override // nk.e, nk.k
    public void b() throws IOException {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioFixedConvertProcess", "flushCache", null);
        if (this.f312440r == null) {
            m2.e("MicroMsg.Mix.AudioFixedConvertProcess", "flushCache, inputStream is null", null);
            return;
        }
        kk.d dVar = this.f312438p;
        if (dVar.f290806b) {
            m2.e("MicroMsg.Mix.AudioFixedConvertProcess", "flushCache, cache is complete", null);
            return;
        }
        int i17 = 0;
        while (i17 != -1) {
            byte[] bArr = new byte[3536];
            try {
                i17 = this.f312440r.read(bArr, 0, 3536);
            } catch (Exception e16) {
                m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e16, "readPcmDataTrack", new Object[0]);
            }
            if (i17 > 0) {
                kk.e eVarB = lk.i.a().b();
                eVarB.f290825f = bArr;
                dVar.m(eVarB);
            }
        }
        dVar.a();
    }

    @Override // nk.e, nk.k
    public kk.e c(int i16) {
        InputStream inputStream = this.f312440r;
        if (inputStream == null) {
            int i17 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioFixedConvertProcess", "readPcmDataTrack, inputStream is null", null);
            return null;
        }
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            try {
                if (inputStream.read(bArr, 0, i16) > 0) {
                    kk.e eVarB = lk.i.a().b();
                    eVarB.f290825f = bArr;
                    return eVarB;
                }
                int i18 = uk.b.f373543a;
                m2.e("MicroMsg.Mix.AudioFixedConvertProcess", "readPcmDataTrack readSize is 0", null);
            } catch (Exception e16) {
                int i19 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e16, "readPcmDataTrack", new Object[0]);
            }
        }
        return null;
    }

    @Override // nk.e, nk.k
    public void d() throws IOException {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioFixedConvertProcess", "finishProcess", null);
        try {
            OutputStream outputStream = this.f312439q;
            if (outputStream != null) {
                outputStream.flush();
                this.f312439q.close();
                this.f312439q = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e16, "finishProcess", new Object[0]);
        }
        Runtime.getRuntime().gc();
    }

    @Override // nk.e
    public l e() {
        return c.a(1);
    }

    @Override // nk.e, nk.k
    public void release() throws IOException {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioFixedConvertProcess", "release", null);
        super.release();
        try {
            OutputStream outputStream = this.f312439q;
            if (outputStream != null) {
                outputStream.flush();
                this.f312439q.close();
                this.f312439q = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e16, "outputStream close", new Object[0]);
        }
        try {
            InputStream inputStream = this.f312440r;
            if (inputStream != null) {
                inputStream.close();
                this.f312440r = null;
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.Mix.AudioFixedConvertProcess", e17, "inputStream close", new Object[0]);
        }
    }
}
