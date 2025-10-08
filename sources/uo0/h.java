package uo0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f374578d;

    /* renamed from: e */
    public final /* synthetic */ pq0.a0 f374579e;

    /* renamed from: f */
    public final /* synthetic */ MJID f374580f;

    public h(f0 f0Var, pq0.a0 a0Var, MJID mjid) {
        this.f374578d = f0Var;
        this.f374579e = a0Var;
        this.f374580f = mjid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pq0.v vVar;
        List list;
        f0 f0Var = this.f374578d;
        int i16 = (int) (f0Var.getContext().getResources().getDisplayMetrics().widthPixels * 0.5f);
        f0Var.e4().b(this.f374579e, new mq0.j(x3.d.a(i16, (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 40), i16, 0), (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 48)), f0Var.getMainScope());
        f0Var.e4().setPlaybackStateListener(f0Var.H);
        f0Var.e4().setTimelineScaleListener(f0Var.I);
        f0Var.e4().setScrollTimeChangedListener(f0Var.F);
        f0Var.e4().setTimelineItemDecorationTrimListener(f0Var.G);
        f0Var.e4().setScrollStateChangeListener(f0Var.f374570J);
        DurationModifyTimelineView durationModifyTimelineViewE4 = f0Var.e4();
        x0 mainScope = f0Var.getMainScope();
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        pq0.a0 timelineVM = durationModifyTimelineViewE4.getTimelineVM();
        if (timelineVM != null && (vVar = timelineVM.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                durationModifyTimelineViewE4.getThumbnailProviderManager().d(rVar.f329848b);
                if (rVar.f329849c != bg.m.Transition) {
                    kotlinx.coroutines.l.d(mainScope, null, null, new k0(durationModifyTimelineViewE4, rVar, null), 3, null);
                }
            }
        }
        f0Var.e4().setSegmentID$plugin_mj_template_release(this.f374580f);
        DurationModifyTimelineView durationModifyTimelineViewE42 = f0Var.e4();
        List list2 = f0Var.C;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
        Iterator it5 = ((ArrayList) list2).iterator();
        while (it5.hasNext()) {
            arrayList.add(((o0) it5.next()).f374601a);
        }
        durationModifyTimelineViewE42.setAdditionalSnapTimeList$plugin_mj_template_release(arrayList);
        f0Var.e4().setTransitionShadowedChecker$plugin_mj_template_release(i.f374582d);
        BaseTimelineView.l(f0Var.e4(), f0Var.G3().Y3(), false, 2, null);
    }
}
