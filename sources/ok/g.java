package ok;

import android.media.MediaExtractor;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.Arrays;
import vn.i1;

/* loaded from: classes13.dex */
public class g extends d {
    public static int H;
    public static int I;
    public long A;
    public int B;
    public byte[] C;
    public byte[] D;
    public int E;
    public final byte[] F;
    public int G;

    /* renamed from: u */
    public MediaExtractor f320307u;

    /* renamed from: v */
    public i1 f320308v;

    /* renamed from: w */
    public k f320309w;

    /* renamed from: x */
    public String f320310x;

    /* renamed from: y */
    public int f320311y;

    /* renamed from: z */
    public long f320312z;

    public g(rk.h hVar, tk.c cVar) {
        super(hVar, cVar);
        this.f320310x = null;
        this.f320311y = 2;
        this.f320312z = 0L;
        this.A = 0L;
        this.B = 14144;
        this.C = new byte[14144];
        this.D = new byte[3536];
        this.E = 3536;
        this.F = new byte[3536];
        this.G = 0;
    }

    public void B(kk.d dVar) {
        int i16 = this.G;
        if (i16 <= 0) {
            return;
        }
        if (i16 > 3536) {
            int i17 = i16 / 3536;
            int i18 = i16 % 3536;
            for (int i19 = 0; i19 < i17; i19++) {
                byte[] bArr = new byte[3536];
                System.arraycopy(this.C, i19 * 3536, bArr, 0, 3536);
                H(dVar, bArr);
            }
            byte[] bArr2 = this.F;
            System.arraycopy(this.C, i17 * 3536, bArr2, 0, i18);
            Arrays.fill(this.C, 0, this.B, (byte) 0);
            System.arraycopy(bArr2, 0, this.C, 0, i18);
            this.G = i18;
        }
        int i26 = this.G;
        if (i26 <= 3536) {
            byte[] bArr3 = new byte[3536];
            System.arraycopy(this.C, 0, bArr3, 0, i26);
            H(dVar, bArr3);
            this.G = 0;
        }
    }

    public void C(kk.d dVar) {
        nk.k kVar = this.f320290e;
        if (kVar == null) {
            B(dVar);
            dVar.a();
            return;
        }
        kVar.d();
        lk.e eVarC = lk.e.c();
        String str = dVar.f290807c;
        synchronized (eVarC) {
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioCachePathMgr", "append path:%s", str);
            String strA = uk.d.a("" + str.hashCode());
            if (!eVarC.f298504a.contains(strA)) {
                eVarC.f298504a.add(strA);
            }
        }
        if (i()) {
            m2.j("MicroMsg.Mix.AudioDecoderMediaCodec", "flushCache", null);
            this.f320290e.b();
        } else if (!h()) {
            m2.j("MicroMsg.Mix.AudioDecoderMediaCodec", "writeCacheAndPlay", null);
            A(dVar);
        } else {
            m2.j("MicroMsg.Mix.AudioDecoderMediaCodec", "flushCache and readCacheAndPlay", null);
            this.f320290e.b();
            u();
        }
    }

    public void D(kk.d dVar, ByteBuffer byteBuffer, int i16) {
        if (this.f320290e == null) {
            E(dVar, byteBuffer, i16);
            return;
        }
        if (i16 != this.E) {
            this.E = i16;
            this.D = new byte[i16];
        }
        byteBuffer.get(this.D);
        this.f320287b.a().getClass();
        this.f320290e.a(this.D);
    }

    public void E(kk.d dVar, ByteBuffer byteBuffer, int i16) {
        byte[] bArr;
        int i17;
        if (3536 == i16) {
            bArr = new byte[i16];
            byteBuffer.get(bArr);
        } else {
            if (i16 != this.E) {
                this.E = i16;
                this.D = new byte[i16];
            }
            Arrays.fill(this.D, 0, this.E, (byte) 0);
            byteBuffer.get(this.D, 0, this.E);
            bArr = this.D;
        }
        this.f320287b.a().getClass();
        if (bArr == null) {
            int i18 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioDecoderMediaCodec", "pushBuffer chunk is null", null);
            return;
        }
        int length = bArr.length;
        if (length == 3536) {
            if (this.G > 0) {
                B(dVar);
            }
            H(dVar, bArr);
            return;
        }
        if (length != 3536) {
            if (length > this.B) {
                while (true) {
                    i17 = this.B;
                    if (i17 >= length) {
                        break;
                    } else {
                        this.B = i17 + 3536;
                    }
                }
                byte[] bArr2 = new byte[i17];
                int i19 = this.G;
                if (i19 > 0) {
                    System.arraycopy(this.C, 0, bArr2, 0, i19);
                }
                this.C = bArr2;
            }
            int i26 = this.G;
            int i27 = i26 + length;
            System.arraycopy(bArr, 0, this.C, i26, length);
            int i28 = i27 / 3536;
            int i29 = i27 % 3536;
            for (int i36 = 0; i36 < i28; i36++) {
                byte[] bArr3 = new byte[3536];
                System.arraycopy(this.C, i36 * 3536, bArr3, 0, 3536);
                H(dVar, bArr3);
            }
            byte[] bArr4 = this.F;
            System.arraycopy(this.C, i28 * 3536, bArr4, 0, i29);
            Arrays.fill(this.C, 0, this.B, (byte) 0);
            System.arraycopy(bArr4, 0, this.C, 0, i29);
            this.G = i29;
        }
    }

    public final void F() {
        try {
            i1 i1Var = this.f320308v;
            if (i1Var != null) {
                i1Var.y();
                this.f320308v.q();
                this.f320308v = null;
            }
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioDecoderMediaCodec", e16, "releaseMediaCodec", new Object[0]);
        }
    }

    public final void G() {
        try {
            MediaExtractor mediaExtractor = this.f320307u;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                this.f320307u = null;
            }
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioDecoderMediaCodec", e16, "releaseMediaExtractor", new Object[0]);
        }
        try {
            k kVar = this.f320309w;
            if (kVar != null) {
                kVar.close();
                this.f320309w = null;
            }
        } catch (Exception e17) {
            int i17 = uk.b.f373543a;
            m2.n("MicroMsg.Mix.AudioDecoderMediaCodec", e17, "releaseDataSource", new Object[0]);
        }
    }

    public void H(kk.d dVar, byte[] bArr) {
        kk.e eVarB = lk.i.a().b();
        eVarB.f290825f = bArr;
        eVarB.f290821b = this.f320300o;
        eVarB.f290822c = this.f320301p;
        eVarB.f290823d = this.f320311y;
        dVar.m(eVarB);
        z(eVarB);
    }

    @Override // ok.p
    public void b() {
        G();
        F();
        nk.k kVar = this.f320290e;
        if (kVar != null) {
            kVar.d();
            this.f320290e.release();
            this.f320290e = null;
        }
        this.f320291f = null;
        this.f320310x = null;
        this.f320300o = 0;
        this.f320301p = 0;
        this.f320312z = 0L;
        this.A = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:316:0x01cf  */
    @Override // ok.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ok.g.l():void");
    }
}
