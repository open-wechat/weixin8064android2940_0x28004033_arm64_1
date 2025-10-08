package xa2;

import android.content.Context;
import android.view.View;
import ba2.q1;
import com.tencent.mm.R;
import ei0.v0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.n;
import tw4.u7;
import vh0.p;
import zd2.p2;
import zd2.x0;

/* loaded from: classes3.dex */
public class j extends e {

    /* renamed from: v */
    public final View f421861v;

    /* renamed from: w */
    public final View f421862w;

    /* renamed from: x */
    public final oh5.g f421863x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, tb2.e liveData, View root, n92.c pluginAbility, n92.e micUserInterface, n92.d dVar) {
        super(context, liveData, root, pluginAbility, micUserInterface, dVar);
        o.g(context, "context");
        o.g(liveData, "liveData");
        o.g(root, "root");
        o.g(pluginAbility, "pluginAbility");
        o.g(micUserInterface, "micUserInterface");
        this.f421861v = root.findViewById(R.id.jjc);
        View viewFindViewById = root.findViewById(R.id.qu5);
        this.f421862w = viewFindViewById;
        this.f421863x = oh5.h.a(new i(liveData, context, pluginAbility));
        viewFindViewById.setOnClickListener(this);
    }

    @Override // xa2.e
    public x92.h j() {
        return new x92.l(this.f421840d, this.f421843g, new g(this));
    }

    @Override // xa2.e, android.view.View.OnClickListener
    public void onClick(View view) {
        p pVar;
        super.onClick(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id6 = this.f421862w.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            n92.c cVar = this.f421843g;
            v0 v0VarH = cVar.h();
            boolean z16 = false;
            boolean z17 = (v0VarH == null || (pVar = v0VarH.D) == null || !pVar.f381735i) ? false : true;
            Context context = this.f421840d;
            if (z17) {
                u7.m(context, context.getResources().getString(R.string.mln));
            } else if (((p2) cVar.m().a(p2.class)).N3()) {
                u7.m(context, context.getResources().getString(R.string.m0r));
            } else {
                z16 = true;
            }
            if (z16) {
                ((q1) ((n) this.f421863x).getValue()).D(((p2) this.f421841e.a(p2.class)).f443986p, true);
                m();
            }
        }
    }

    @Override // xa2.e
    public void r(String source) {
        o.g(source, "source");
        super.r(source);
        if (s()) {
            View view = this.f421862w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f421861v;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f421861v;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f421862w;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorAcceptPanelWidget", "updatePanelData", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oh5.g gVar = this.f421853t;
        if (((x92.h) ((n) gVar).getValue()).o()) {
            x92.h hVar = (x92.h) ((n) gVar).getValue();
            x92.l lVar = hVar instanceof x92.l ? (x92.l) hVar : null;
            if (lVar != null) {
                lVar.B.k(lVar.f421589h.m());
            }
        }
    }

    public boolean s() {
        n92.c cVar = this.f421843g;
        return ((x0) cVar.m().a(x0.class)).S3() ? ((x0) cVar.m().a(x0.class)).O3() : ((zd2.v0) cVar.m().a(zd2.v0.class)).D;
    }
}
