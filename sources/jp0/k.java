package jp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import qr0.t;

/* loaded from: classes12.dex */
public final class k implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClipTimelineView f281667a;

    public k(ClipTimelineView clipTimelineView) {
        this.f281667a = clipTimelineView;
    }

    @Override // jp0.a
    public void a(MJTime targetTime) {
        kotlin.jvm.internal.o.g(targetTime, "targetTime");
        BaseTimelineView.l(this.f281667a, targetTime, false, 2, null);
    }

    @Override // jp0.a
    public void b(double d16, boolean z16) {
        int i16 = ClipTimelineView.L;
        t scrollHelper = this.f281667a.getScrollHelper();
        if (scrollHelper != null) {
            scrollHelper.d(d16, z16);
        }
    }
}
