package ii1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import rd5.t0;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f270206f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f270207g;

    public g(z zVar, boolean z16, boolean z17, di5.a aVar) {
        this.f270204d = zVar;
        this.f270205e = z16;
        this.f270206f = z17;
        this.f270207g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f270204d;
        boolean z16 = this.f270205e;
        ContentFloatBallView contentFloatBallView = zVar.f270243f;
        kotlin.jvm.internal.o.d(contentFloatBallView);
        zVar.n(z16, true, 1.0f, contentFloatBallView.getCollapseScale(), this.f270206f);
        ((t0) t0.f344539d).B(new f(this.f270204d, this.f270205e, this.f270207g));
    }
}
