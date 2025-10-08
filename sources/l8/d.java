package l8;

import j9.d0;

/* loaded from: classes15.dex */
public class d implements i, g8.m {

    /* renamed from: a */
    public long[] f296490a;

    /* renamed from: b */
    public long[] f296491b;

    /* renamed from: c */
    public long f296492c = -1;

    /* renamed from: d */
    public long f296493d = -1;

    /* renamed from: e */
    public final /* synthetic */ e f296494e;

    public d(e eVar) {
        this.f296494e = eVar;
    }

    @Override // l8.i
    public long a(g8.f fVar) {
        long j16 = this.f296493d;
        if (j16 < 0) {
            return -1L;
        }
        long j17 = -(j16 + 2);
        this.f296493d = -1L;
        return j17;
    }

    @Override // g8.m
    public boolean b() {
        return true;
    }

    @Override // g8.m
    public long c(long j16) {
        return this.f296492c + this.f296491b[d0.c(this.f296490a, (this.f296494e.f296526i * j16) / 1000000, true, true)];
    }

    @Override // l8.i
    public g8.m d() {
        return this;
    }

    @Override // l8.i
    public long e(long j16) {
        long j17 = (this.f296494e.f296526i * j16) / 1000000;
        this.f296493d = this.f296490a[d0.c(this.f296490a, j17, true, true)];
        return j17;
    }

    @Override // g8.m
    public long g() {
        return (this.f296494e.f296495n.f278597d * 1000000) / r0.f278594a;
    }
}
