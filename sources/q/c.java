package q;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.video.FinderFluentVideoView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.tav.core.AssetExtension;
import di5.l;
import kotlin.jvm.internal.q;
import oe2.p4;
import oh5.f0;
import xm2.k8;
import xm2.m7;
import xm2.n9;
import xm2.o9;

/* loaded from: classes15.dex */
public final class c extends q implements l {
    public final /* synthetic */ FinderVideoLayout C;
    public final /* synthetic */ aq2.a D;
    public final /* synthetic */ m7 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderVideoLayout finderVideoLayout, aq2.a aVar, m7 m7Var) {
        super(1);
        this.C = finderVideoLayout;
        this.D = aVar;
        this.E = m7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 o9Var = (o9) obj;
        FinderVideoLayout finderVideoLayout = this.C;
        finderVideoLayout.setVideoView(o9Var);
        ((FinderVideoRecycler) finderVideoLayout.getVideoCore().v()).K3(o9Var);
        if (o9Var != null) {
            o9Var.setFinderVideoPlayTrace(this.D);
            m7 m7Var = this.E;
            m7Var.f425067g = true;
            FeedData feedData = m7Var.f425061a;
            finderVideoLayout.getVideoCore().t(feedData.getExpectId());
            boolean isNeverStart = o9Var.getIsNeverStart();
            p4 p4Var = m7Var.f425063c;
            if (isNeverStart || o9Var.getIsPreloadedView() || (o9Var instanceof FinderFluentVideoView)) {
                n9 seekBarLayout = finderVideoLayout.getSeekBarLayout();
                if (seekBarLayout != null) {
                    seekBarLayout.setVisibility(0);
                }
                if (o9Var instanceof FinderFluentVideoView) {
                    o9Var.setAlpha(1.0f);
                } else {
                    o9Var.setAlpha(0.0f);
                }
                finderVideoLayout.S(o9Var, p4Var, m7Var.f425066f, feedData);
            } else if ((o9Var instanceof FinderThumbPlayerProxy) && ((FinderThumbPlayerProxy) o9Var).getCurrentPlayState() == 6) {
                finderVideoLayout.y(AssetExtension.SCENE_PLAY);
            }
            finderVideoLayout.u(o9Var, p4Var, m7Var.f425065e);
        } else {
            finderVideoLayout.X(new k8(finderVideoLayout));
        }
        return f0.f319900a;
    }
}
