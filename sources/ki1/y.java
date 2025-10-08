package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289891d;

    public y(ContentFloatBallView contentFloatBallView) {
        this.f289891d = contentFloatBallView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f289891d.setVisibility(0);
    }
}
