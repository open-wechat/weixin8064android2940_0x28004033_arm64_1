package am5;

import bm5.c0;
import bm5.o;
import java.io.IOException;
import java.util.Random;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4580a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f4581b;

    /* renamed from: c, reason: collision with root package name */
    public final bm5.l f4582c;

    /* renamed from: d, reason: collision with root package name */
    public final bm5.k f4583d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4584e;

    /* renamed from: f, reason: collision with root package name */
    public final bm5.k f4585f = new bm5.k();

    /* renamed from: g, reason: collision with root package name */
    public final l f4586g = new l(this);

    /* renamed from: h, reason: collision with root package name */
    public boolean f4587h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f4588i;

    /* renamed from: j, reason: collision with root package name */
    public final bm5.i f4589j;

    public m(boolean z16, bm5.l lVar, Random random) {
        if (lVar == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.f4580a = z16;
        this.f4582c = lVar;
        this.f4583d = lVar.l();
        this.f4581b = random;
        this.f4588i = z16 ? new byte[4] : null;
        this.f4589j = z16 ? new bm5.i() : null;
    }

    public final void a(int i16, o oVar) throws IOException {
        if (this.f4584e) {
            throw new IOException("closed");
        }
        int iL = oVar.l();
        if (iL > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        bm5.k kVar = this.f4583d;
        kVar.E(i16 | 128);
        if (this.f4580a) {
            kVar.E(iL | 128);
            Random random = this.f4581b;
            byte[] bArr = this.f4588i;
            random.nextBytes(bArr);
            kVar.B(bArr);
            if (iL > 0) {
                long j16 = kVar.f17066e;
                kVar.A(oVar);
                bm5.i iVar = this.f4589j;
                kVar.j(iVar);
                iVar.a(j16);
                i.b(iVar, bArr);
                iVar.close();
            }
        } else {
            kVar.E(iL);
            kVar.A(oVar);
        }
        this.f4582c.flush();
    }

    public void b(int i16, long j16, boolean z16, boolean z17) {
        if (this.f4584e) {
            throw new IOException("closed");
        }
        if (!z16) {
            i16 = 0;
        }
        if (z17) {
            i16 |= 128;
        }
        bm5.k kVar = this.f4583d;
        kVar.E(i16);
        boolean z18 = this.f4580a;
        int i17 = z18 ? 128 : 0;
        if (j16 <= 125) {
            kVar.E(((int) j16) | i17);
        } else if (j16 <= 65535) {
            kVar.E(i17 | 126);
            kVar.N((int) j16);
        } else {
            kVar.E(i17 | 127);
            c0 c0VarZ = kVar.z(8);
            int i18 = c0VarZ.f17031c;
            int i19 = i18 + 1;
            byte[] bArr = c0VarZ.f17029a;
            bArr[i18] = (byte) ((j16 >>> 56) & 255);
            int i26 = i19 + 1;
            bArr[i19] = (byte) ((j16 >>> 48) & 255);
            int i27 = i26 + 1;
            bArr[i26] = (byte) ((j16 >>> 40) & 255);
            int i28 = i27 + 1;
            bArr[i27] = (byte) ((j16 >>> 32) & 255);
            int i29 = i28 + 1;
            bArr[i28] = (byte) ((j16 >>> 24) & 255);
            int i36 = i29 + 1;
            bArr[i29] = (byte) ((j16 >>> 16) & 255);
            int i37 = i36 + 1;
            bArr[i36] = (byte) ((j16 >>> 8) & 255);
            bArr[i37] = (byte) (255 & j16);
            c0VarZ.f17031c = i37 + 1;
            kVar.f17066e += 8;
        }
        bm5.k kVar2 = this.f4585f;
        if (z18) {
            Random random = this.f4581b;
            byte[] bArr2 = this.f4588i;
            random.nextBytes(bArr2);
            kVar.B(bArr2);
            if (j16 > 0) {
                long j17 = kVar.f17066e;
                kVar.C1(kVar2, j16);
                bm5.i iVar = this.f4589j;
                kVar.j(iVar);
                iVar.a(j17);
                i.b(iVar, bArr2);
                iVar.close();
            }
        } else {
            kVar.C1(kVar2, j16);
        }
        this.f4582c.v0();
    }
}
