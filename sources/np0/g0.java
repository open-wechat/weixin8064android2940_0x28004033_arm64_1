package np0;

import android.view.View;
import android.widget.HorizontalScrollView;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class g0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f313110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313111e;

    public g0(d dVar, j2 j2Var) {
        this.f313110d = dVar;
        this.f313111e = j2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        View view;
        View view2;
        pq0.r rVar = (pq0.r) obj;
        bg.m mVar = rVar != null ? rVar.f329849c : null;
        bg.m mVar2 = bg.m.Narration;
        d dVar = this.f313110d;
        j2 j2Var = this.f313111e;
        if (mVar == mVar2) {
            kotlin.jvm.internal.o.e(rVar, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.movie_composing.timeline.viewmodel.NarrationSegmentViewModel");
            pq0.q qVar = (pq0.q) rVar;
            dVar.getClass();
            View viewFindViewWithTag = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338320s);
            View viewFindViewWithTag2 = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(a.f313056d);
            View viewFindViewWithTag3 = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338322u);
            View viewFindViewWithTag4 = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338323v);
            if (qVar.f329845t != ho0.u.f263605i) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                view = viewFindViewWithTag4;
                view2 = viewFindViewWithTag3;
                ie0.a.d(viewFindViewWithTag, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewWithTag2, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                view = viewFindViewWithTag4;
                view2 = viewFindViewWithTag3;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewWithTag, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewWithTag2, arrayList4.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewWithTag2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewWithTag2, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            boolean z16 = !qVar.F().isEmpty();
            kotlin.jvm.internal.o.d(view2);
            dVar.B(view2, z16);
            kotlin.jvm.internal.o.d(view);
            dVar.B(view, z16);
            dVar.getNarrationLayout$plugin_mj_template_release().setVisibility(8);
            HorizontalScrollView horizontalScrollView = dVar.C;
            if (horizontalScrollView == null) {
                kotlin.jvm.internal.o.o("containerOfOptContainer");
                throw null;
            }
            horizontalScrollView.setVisibility(0);
            View view3 = dVar.E;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("longPlayCursor");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationSegmentEditOption", "(Lcom/tencent/mm/mj_publisher/finder/movie_composing/timeline/viewmodel/NarrationSegmentViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j2.h4(j2Var, rVar);
            Segment segment = qVar.f329847a;
            kotlin.jvm.internal.o.e(segment, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.NarrationSegment");
            rq0.u0 u0VarC3 = j2Var.C3();
            MJID mjid = ((NarrationSegment) segment).f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            if (!u0VarC3.Y3(mjid)) {
                rq0.u0.c4(j2Var.C3(), mjid, false, !j2Var.G3().d4(), 2, null);
            }
        } else {
            dVar.getNarrationLayout$plugin_mj_template_release().setVisibility(0);
            HorizontalScrollView horizontalScrollView2 = dVar.C;
            if (horizontalScrollView2 == null) {
                kotlin.jvm.internal.o.o("containerOfOptContainer");
                throw null;
            }
            horizontalScrollView2.setVisibility(8);
            View view4 = dVar.E;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("longPlayCursor");
                throw null;
            }
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view4, arrayList6.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/narration/NarrationPanel", "showNarrationLayout", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            j2Var.C3().R3(false);
        }
        j2Var.E4();
    }
}
