package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes15.dex */
public final class q implements h {

    /* renamed from: a, reason: collision with root package name */
    public final j9.p f303243a = new j9.p(10);

    /* renamed from: b, reason: collision with root package name */
    public g8.o f303244b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f303245c;

    /* renamed from: d, reason: collision with root package name */
    public long f303246d;

    /* renamed from: e, reason: collision with root package name */
    public int f303247e;

    /* renamed from: f, reason: collision with root package name */
    public int f303248f;

    @Override // m8.h
    public void a(j9.p pVar) {
        if (this.f303245c) {
            int i16 = pVar.f278623c - pVar.f278622b;
            int i17 = this.f303248f;
            if (i17 < 10) {
                int iMin = Math.min(i16, 10 - i17);
                byte[] bArr = pVar.f278621a;
                int i18 = pVar.f278622b;
                j9.p pVar2 = this.f303243a;
                System.arraycopy(bArr, i18, pVar2.f278621a, this.f303248f, iMin);
                if (this.f303248f + iMin == 10) {
                    pVar2.w(0);
                    if (73 != pVar2.m() || 68 != pVar2.m() || 51 != pVar2.m()) {
                        this.f303245c = false;
                        return;
                    } else {
                        pVar2.x(3);
                        this.f303247e = pVar2.l() + 10;
                    }
                }
            }
            int iMin2 = Math.min(i16, this.f303247e - this.f303248f);
            this.f303244b.d(pVar, iMin2);
            this.f303248f += iMin2;
        }
    }

    @Override // m8.h
    public void b() {
        this.f303245c = false;
    }

    @Override // m8.h
    public void c() {
        int i16;
        if (this.f303245c && (i16 = this.f303247e) != 0 && this.f303248f == i16) {
            this.f303244b.c(this.f303246d, 1, i16, 0, null);
            this.f303245c = false;
        }
    }

    @Override // m8.h
    public void d(long j16, boolean z16) {
        if (z16) {
            this.f303245c = true;
            this.f303246d = j16;
            this.f303247e = 0;
            this.f303248f = 0;
        }
    }

    @Override // m8.h
    public void e(g8.g gVar, g0 g0Var) {
        g0Var.a();
        g0Var.b();
        g8.o oVarK = gVar.k(g0Var.f303147d, 4);
        this.f303244b = oVarK;
        g0Var.b();
        oVarK.a(Format.f(g0Var.f303148e, MimeTypes.APPLICATION_ID3, null, -1, null));
    }
}
