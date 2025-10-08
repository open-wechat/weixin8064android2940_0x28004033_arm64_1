package ii1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f270218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f270219f;

    public k(z zVar, boolean z16, ValueAnimator valueAnimator) {
        this.f270217d = zVar;
        this.f270218e = z16;
        this.f270219f = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f270217d;
        boolean z16 = this.f270218e;
        ContentFloatBallView contentFloatBallView = zVar.f270243f;
        kotlin.jvm.internal.o.d(contentFloatBallView);
        zVar.n(z16, true, 0.0f, contentFloatBallView.getCollapseScale(), false);
        this.f270219f.start();
    }
}
