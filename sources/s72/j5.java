package s72;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.convert.view.FinderLiveFeedToastView;
import java.util.ArrayList;
import java.util.LinkedList;
import pp2.qa;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e6 f353041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedToastView f353042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f353043f;

    public j5(e6 e6Var, FinderLiveFeedToastView finderLiveFeedToastView, Context context) {
        this.f353041d = e6Var;
        this.f353042e = finderLiveFeedToastView;
        this.f353043f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinkedList list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveNotInterestedController$genToastView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.q1 q1Var = yc2.q1.B2;
        e6 e6Var = this.f353041d;
        qa.j5((qa) mVarC, q1Var, ph5.c1.k(new oh5.l("liveId", e6.N3(e6Var)), new oh5.l("feedId", e6.M3(e6Var)), new oh5.l("panel_sence", "1")), null, null, null, null, false, 124, null);
        o4 o4Var = (o4) e6Var.A3(o4.class);
        if ((o4Var == null || o4Var.O3(this.f353042e)) ? false : true) {
            if (e6Var.f352914g == null) {
                Context context = this.f353043f;
                u72.m mVar = new u72.m(context);
                e6Var.f352914g = mVar;
                String string = context.getString(R.string.llt);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                mVar.f370746d = string;
                String string2 = context.getString(R.string.lmb);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                mVar.f370745c = string2;
                bs0 bs0Var = e6Var.f352913f;
                LinkedList list2 = bs0Var != null ? bs0Var.getList(2) : null;
                LinkedList linkedList = mVar.f370744b;
                linkedList.clear();
                if (list2 != null) {
                    linkedList.addAll(list2);
                }
                mVar.f370748f = new b6(e6Var, context);
                mVar.f370747e = new c6(e6Var);
                mVar.f370749g = d6.f352890d;
                mVar.c();
            } else {
                bs0 bs0Var2 = e6Var.f352913f;
                if (bs0Var2 != null && (list = bs0Var2.getList(2)) != null) {
                    u72.m mVar2 = e6Var.f352914g;
                    if (mVar2 != null) {
                        mVar2.b(list);
                    }
                    u72.m mVar3 = e6Var.f352914g;
                    if (mVar3 != null) {
                        mVar3.c();
                    }
                }
            }
            o4 o4Var2 = (o4) e6Var.A3(o4.class);
            if (o4Var2 != null) {
                o4Var2.R3();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(e6Var.f352912e, "toast already runing dismiss anim, can not open bottom sheet", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveNotInterestedController$genToastView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
