package cp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f204756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f204758f;

    public c6(q6 q6Var, pq0.a0 a0Var, di5.a aVar) {
        this.f204756d = q6Var;
        this.f204757e = a0Var;
        this.f204758f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pq0.v vVar;
        List list;
        q6 q6Var = this.f204756d;
        q6Var.n4().b(this.f204757e, new mq0.j(x3.d.a(((Number) ((oh5.n) q6Var.B).getValue()).intValue(), ((Number) ((oh5.n) q6Var.C).getValue()).intValue(), ((Number) ((oh5.n) q6Var.B).getValue()).intValue(), 0), (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 48)), q6Var.getMainScope());
        q6Var.n4().setScrollTimeChangedListener(q6Var.I);
        q6Var.n4().setScrollStateChangeListener(q6Var.f204998J);
        ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineViewN4 = q6Var.n4();
        kotlinx.coroutines.x0 mainScope = q6Var.getMainScope();
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        pq0.a0 timelineVM = clipStorylineSegmentTimelineViewN4.getTimelineVM();
        if (timelineVM != null && (vVar = timelineVM.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                clipStorylineSegmentTimelineViewN4.getThumbnailProviderManager().d(rVar.f329848b);
                if (rVar.f329849c == bg.m.Transition) {
                    break;
                } else {
                    kotlinx.coroutines.l.d(mainScope, null, null, new h5(clipStorylineSegmentTimelineViewN4, rVar, null), 3, null);
                }
            }
        }
        q6Var.n4().setIgnoreStartTimeInMedia(true);
        q6Var.i4().a();
        q6Var.i4().setCursorMoveListener(q6Var.K);
        q6Var.i4().setTimelineViewScrollListener(q6Var.L);
        this.f204758f.invoke();
    }
}
