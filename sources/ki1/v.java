package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes7.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289869d;

    public v(ContentFloatBallView contentFloatBallView) {
        this.f289869d = contentFloatBallView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f289869d.getCollapseView().setVisibility(0);
    }
}
