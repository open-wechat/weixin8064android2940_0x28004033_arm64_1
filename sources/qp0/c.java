package qp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.narration.timeline.NarrationTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.jvm.internal.o;
import qr0.t;

/* loaded from: classes12.dex */
public final class c implements jp0.a {

    /* renamed from: a */
    public final /* synthetic */ NarrationTimelineView f338693a;

    public c(NarrationTimelineView narrationTimelineView) {
        this.f338693a = narrationTimelineView;
    }

    @Override // jp0.a
    public void a(MJTime targetTime) {
        o.g(targetTime, "targetTime");
        BaseTimelineView.l(this.f338693a, targetTime, false, 2, null);
    }

    @Override // jp0.a
    public void b(double d16, boolean z16) {
        int i16 = NarrationTimelineView.E;
        t scrollHelper = this.f338693a.getScrollHelper();
        if (scrollHelper != null) {
            scrollHelper.d(d16, z16);
        }
    }
}
