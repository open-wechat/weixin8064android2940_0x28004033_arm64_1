package wk;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes13.dex */
public class r extends e4 {

    /* renamed from: g, reason: collision with root package name */
    public final long f392632g;

    public r(t tVar, long j16) {
        super(new p(tVar), true);
        this.f392632g = 0L;
        this.f392632g = j16;
    }

    @Override // com.tencent.mm.sdk.platformtools.e4
    public void c(long j16, long j17) {
        if (e()) {
            long j18 = this.f392632g;
            if (j18 > 0) {
                postDelayed(new q(this), j18);
            }
        }
        super.c(j16, j17);
    }

    @Override // com.tencent.mm.sdk.platformtools.e4
    public void d() {
        super.d();
    }
}
