package j24;

import com.tencent.mm.autogen.mmdata.rpt.WCStoryVideoPlayReportStruct;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryVideoView f276451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WCStoryVideoPlayReportStruct f276452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f276453f;

    public y1(StoryVideoView storyVideoView, WCStoryVideoPlayReportStruct wCStoryVideoPlayReportStruct, long j16) {
        this.f276451d = storyVideoView;
        this.f276452e = wCStoryVideoPlayReportStruct;
        this.f276453f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = StoryVideoView.T1;
        StoryVideoView storyVideoView = this.f276451d;
        m2.j(storyVideoView.f179440e, "reportStopLocalVideo", null);
        com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class);
        String str = storyVideoView.f67521l1;
        ((n90.e) oVar).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            long j16 = bVarC.f152630a;
            WCStoryVideoPlayReportStruct wCStoryVideoPlayReportStruct = this.f276452e;
            wCStoryVideoPlayReportStruct.f59204h = j16;
            e24.l lVarI = v14.w.f377876t.i();
            long j17 = this.f276453f;
            wCStoryVideoPlayReportStruct.f59202f = (j17 >= 0 ? lVarI.R0((int) j17) : lVarI.S0(j17)) != null ? r1.field_readCount : 0;
            wCStoryVideoPlayReportStruct.f59214r = bVarC.f152631b;
            wCStoryVideoPlayReportStruct.k();
        }
    }
}
