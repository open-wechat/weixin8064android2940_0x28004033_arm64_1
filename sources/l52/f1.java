package l52;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;

/* loaded from: classes13.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f295897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f295898e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(FeedUpdateEvent feedUpdateEvent, p1 p1Var) {
        super(0);
        this.f295897d = feedUpdateEvent;
        this.f295898e = p1Var;
    }

    @Override // di5.a
    public Object invoke() {
        FeedData feedData;
        FeedUpdateEvent feedUpdateEvent = this.f295897d;
        feedUpdateEvent.f51600g.getClass();
        ka kaVar = feedUpdateEvent.f51600g;
        if (kaVar.f213390b == 19) {
            p1 p1Var = this.f295898e;
            q0 q0Var = p1Var.B;
            Long lValueOf = (q0Var == null || (feedData = q0Var.f295959h) == null) ? null : Long.valueOf(feedData.getLiveId());
            m2.j("FinderVideoPassive", "feedChangeListener id:" + kaVar.f213389a + " liveId:" + lValueOf + ", liveStatus:" + kaVar.f213396h, null);
            long j16 = kaVar.f213389a;
            if (j16 != 0 && lValueOf != null && j16 == lValueOf.longValue() && kaVar.f213396h == 2) {
                FinderMegaVideoMiniView finderMegaVideoMiniViewM2 = p1Var.m2();
                finderMegaVideoMiniViewM2.setContentDescription(finderMegaVideoMiniViewM2.getResources().getString(R.string.jp7));
                finderMegaVideoMiniViewM2.isVideoEnd = true;
                finderMegaVideoMiniViewM2.setMusicCtrlBtnStatus(false);
                q0 q0Var2 = p1Var.B;
                FeedData feedData2 = q0Var2 != null ? q0Var2.f295959h : null;
                if (feedData2 != null) {
                    feedData2.setLiveStatus(2);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
