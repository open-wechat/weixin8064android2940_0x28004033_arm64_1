package xm2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;

/* loaded from: classes2.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCardMediaLayout f425281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aq2.a f425282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m7 f425283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(FinderLiveCardMediaLayout finderLiveCardMediaLayout, aq2.a aVar, m7 m7Var) {
        super(1);
        this.f425281d = finderLiveCardMediaLayout;
        this.f425282e = aVar;
        this.f425283f = m7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 o9Var = (o9) obj;
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = this.f425281d;
        finderLiveCardMediaLayout.setVideoView(o9Var);
        ((FinderVideoRecycler) finderLiveCardMediaLayout.getVideoCore().v()).K3(o9Var);
        if (o9Var != null) {
            o9Var.J(finderLiveCardMediaLayout.getScene(), finderLiveCardMediaLayout.getPlayerItemScene());
            o9Var.getVideoView().setTag(R.id.f41989td4, "nearby-live-preview-view-tag");
            o9Var.setFinderVideoPlayTrace(this.f425282e);
            m7 m7Var = this.f425283f;
            m7Var.f425067g = true;
            FeedData feedData = m7Var.f425061a;
            finderLiveCardMediaLayout.getVideoCore().t(feedData.getExpectId());
            boolean isNeverStart = o9Var.getIsNeverStart();
            oe2.p4 p4Var = m7Var.f425063c;
            if (isNeverStart || o9Var.getIsPreloadedView()) {
                s65.a1.f(new u2(finderLiveCardMediaLayout, "neverStart or preloadedView"));
                o9Var.v(p4Var, m7Var.f425066f, feedData);
                o9Var.setVideoPlayLifecycle(finderLiveCardMediaLayout.lifecycle);
                o9Var.setPreloadedView(false);
            }
            finderLiveCardMediaLayout.j(o9Var, p4Var, m7Var.f425065e);
        }
        return oh5.f0.f319900a;
    }
}
