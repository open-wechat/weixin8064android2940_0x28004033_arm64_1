package s72;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.convert.view.FinderLiveFeedToastView;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes2.dex */
public final class j7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f353045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFeedToastView f353046e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f353047f;

    public j7(z7 z7Var, FinderLiveFeedToastView finderLiveFeedToastView, int i16) {
        this.f353045d = z7Var;
        this.f353046e = finderLiveFeedToastView;
        this.f353047f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kotlinx.coroutines.x0 x0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveSatisfactionQuestController$genToastView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z7 z7Var = this.f353045d;
        o4 o4Var = (o4) z7Var.A3(o4.class);
        boolean z16 = false;
        if (o4Var != null && !o4Var.O3(this.f353046e)) {
            z16 = true;
        }
        int i16 = this.f353047f;
        if (z16) {
            u42.g gVar = z7Var.f369882d;
            c75.s0 s0Var = gVar.f369890i;
            Context context = s0Var != null ? s0Var.f20431e : null;
            com.tencent.mm.sdk.platformtools.m2.j(z7Var.f353525e, "[showSatisfactionReasons], context:" + context + ", satisfactionType:" + i16, null);
            if (context != null && (x0Var = gVar.f369888g) != null) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new y7(z7Var, context, i16, null), 2, null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(z7Var.f353525e, "toast already runing dismiss anim, can not open bottom sheet", null);
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.D2, ph5.c1.k(new oh5.l("liveId", z7.N3(z7Var)), new oh5.l("feedId", z7.M3(z7Var)), new oh5.l("panel_sence", "1"), new oh5.l("survey_select", String.valueOf(i16))), null, null, null, null, false, 124, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveSatisfactionQuestController$genToastView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
