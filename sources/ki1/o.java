package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ContentFloatBallView contentFloatBallView) {
        super(0);
        this.f289839d = contentFloatBallView;
    }

    @Override // di5.a
    public Object invoke() {
        ContentFloatBallView contentFloatBallView = this.f289839d;
        ContentFloatBallView.T(contentFloatBallView, 0, false, 2, null);
        contentFloatBallView.getRecyclerViewHelper().k();
        return oh5.f0.f319900a;
    }
}
