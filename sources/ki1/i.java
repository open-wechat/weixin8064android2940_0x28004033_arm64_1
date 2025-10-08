package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289751d;

    public i(ContentFloatBallView contentFloatBallView) {
        this.f289751d = contentFloatBallView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentFloatBallView contentFloatBallView = this.f289751d;
        ContentFloatBallView.J(contentFloatBallView, false, contentFloatBallView.A, false, false, null, false, null, 124, null);
    }
}
