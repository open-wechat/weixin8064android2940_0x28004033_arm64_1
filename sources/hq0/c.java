package hq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.jvm.internal.o;
import qr0.t;

/* loaded from: classes12.dex */
public final class c implements jp0.a {

    /* renamed from: a */
    public final /* synthetic */ CaptionTimelineView f264334a;

    public c(CaptionTimelineView captionTimelineView) {
        this.f264334a = captionTimelineView;
    }

    @Override // jp0.a
    public void a(MJTime targetTime) {
        o.g(targetTime, "targetTime");
        BaseTimelineView.l(this.f264334a, targetTime, false, 2, null);
    }

    @Override // jp0.a
    public void b(double d16, boolean z16) {
        int i16 = CaptionTimelineView.E;
        t scrollHelper = this.f264334a.getScrollHelper();
        if (scrollHelper != null) {
            scrollHelper.d(d16, z16);
        }
    }
}
