package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289781d;

    public k(ContentFloatBallView contentFloatBallView) {
        this.f289781d = contentFloatBallView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentFloatBallView contentFloatBallView = this.f289781d;
        ContentFloatBallView.J(contentFloatBallView, true, contentFloatBallView.A, false, false, null, false, null, 124, null);
        com.tencent.mm.plugin.ball.service.i.a(1, 1, this.f289781d.A ? 1 : 2);
    }
}
