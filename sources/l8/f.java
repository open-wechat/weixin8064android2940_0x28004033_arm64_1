package l8;

import c8.x;
import java.util.Arrays;

/* loaded from: classes15.dex */
public class f implements g8.e {

    /* renamed from: a, reason: collision with root package name */
    public g8.g f296497a;

    /* renamed from: b, reason: collision with root package name */
    public n f296498b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f296499c;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // g8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(g8.f r20, g8.k r21) throws c8.x, java.lang.InterruptedException, java.io.EOFException {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l8.f.a(g8.f, g8.k):int");
    }

    public final boolean b(g8.f fVar) {
        boolean zA;
        boolean zEquals;
        h hVar = new h();
        if (hVar.a(fVar, true) && (hVar.f296506a & 2) == 2) {
            int iMin = Math.min(hVar.f296510e, 8);
            j9.p pVar = new j9.p(iMin);
            ((g8.b) fVar).b(pVar.f278621a, 0, iMin, false);
            pVar.w(0);
            if (pVar.f278623c - pVar.f278622b >= 5 && pVar.m() == 127 && pVar.n() == 1179402563) {
                this.f296498b = new e();
            } else {
                pVar.w(0);
                try {
                    zA = u.a(1, pVar, true);
                } catch (x unused) {
                    zA = false;
                }
                if (zA) {
                    this.f296498b = new q();
                } else {
                    pVar.w(0);
                    int i16 = j.f296513o;
                    int i17 = pVar.f278623c - pVar.f278622b;
                    byte[] bArr = j.f296514p;
                    if (i17 < bArr.length) {
                        zEquals = false;
                    } else {
                        byte[] bArr2 = new byte[bArr.length];
                        pVar.b(bArr2, 0, bArr.length);
                        zEquals = Arrays.equals(bArr2, bArr);
                    }
                    if (zEquals) {
                        this.f296498b = new j();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // g8.e
    public void d(g8.g gVar) {
        this.f296497a = gVar;
    }

    @Override // g8.e
    public boolean e(g8.f fVar) {
        try {
            return b(fVar);
        } catch (x unused) {
            return false;
        }
    }

    @Override // g8.e
    public void release() {
    }

    @Override // g8.e
    public void seek(long j16, long j17) {
        n nVar = this.f296498b;
        if (nVar != null) {
            g gVar = nVar.f296518a;
            h hVar = gVar.f296500a;
            hVar.f296506a = 0;
            hVar.f296507b = 0L;
            hVar.f296508c = 0;
            hVar.f296509d = 0;
            hVar.f296510e = 0;
            gVar.f296501b.s();
            gVar.f296502c = -1;
            gVar.f296504e = false;
            if (j16 == 0) {
                nVar.d(!nVar.f296529l);
            } else if (nVar.f296525h != 0) {
                nVar.f296522e = nVar.f296521d.e(j17);
                nVar.f296525h = 2;
            }
        }
    }
}
