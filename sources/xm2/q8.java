package xm2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class q8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n9 f425133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f425134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f425135f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f425136g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f425137h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f425138i;

    public q8(n9 n9Var, long j16, FinderVideoLayout finderVideoLayout, long j17, int i16, int i17) {
        this.f425133d = n9Var;
        this.f425134e = j16;
        this.f425135f = finderVideoLayout;
        this.f425136g = j17;
        this.f425137h = i16;
        this.f425138i = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n9 n9Var = this.f425133d;
        if (n9Var.getIsSeekBarTrackingTouch()) {
            return;
        }
        long j16 = this.f425134e;
        if (j16 > 0) {
            FinderVideoLayout finderVideoLayout = this.f425135f;
            if (finderVideoLayout.f122956y0 == -1.0f) {
                n9 n9Var2 = this.f425133d;
                long j17 = this.f425136g;
                n9Var2.h((j17 * 1.0f) / j16, j17, j16);
                int i16 = finderVideoLayout.f122935l1;
                int i17 = this.f425137h;
                if (i16 != i17) {
                    int i18 = this.f425138i;
                    n9Var.s((i17 * 1.0f) / i18, i17, i18);
                    finderVideoLayout.f122935l1 = i17;
                }
            }
        }
    }
}
