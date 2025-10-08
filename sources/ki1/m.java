package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f289809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ContentFloatBallView contentFloatBallView, boolean z16) {
        super(0);
        this.f289808d = contentFloatBallView;
        this.f289809e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = ContentFloatBallView.T;
        ContentFloatBallView contentFloatBallView = this.f289808d;
        contentFloatBallView.getClass();
        StringBuilder sb6 = new StringBuilder("updateFloatBallViewDockLeft targetDockLeft: ");
        boolean z16 = this.f289809e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallViewV2", sb6.toString(), null);
        contentFloatBallView.A = z16;
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = contentFloatBallView.f88015t;
        if (contentFloatBallRecyclerView != null) {
            contentFloatBallRecyclerView.setDockLeft(z16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallViewV2", "handleSwitchEdge animationEnd dockLeft: " + contentFloatBallView.A, null);
        contentFloatBallView.B(true, true);
        ii1.z recyclerViewHelper = contentFloatBallView.getRecyclerViewHelper();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", "onEdgeSwitchEnd " + recyclerViewHelper.f270249o, null);
        recyclerViewHelper.f().S(true ^ recyclerViewHelper.f270249o);
        recyclerViewHelper.l();
        recyclerViewHelper.u();
        return oh5.f0.f319900a;
    }
}
