package k83;

import android.graphics.Color;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class c2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g3 f287320d;

    public c2(g3 g3Var) {
        this.f287320d = g3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic$checkScreenProjector$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g3 g3Var = this.f287320d;
        g3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "onScreenCastClicked: ", null);
        r83.g gVar = r83.g.f343355a;
        r83.g.f343357c = System.currentTimeMillis();
        gVar.b(1, 1);
        boolean zA = r83.j.a();
        MultiTalkMainUI multiTalkMainUI = g3Var.f287392a;
        if (zA) {
            com.tencent.mm.plugin.multitalk.model.u0.f141340f++;
            if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t != null) {
                String str = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markClickFileScreenProject", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 0L, 1L);
            multiTalkMainUI.L6();
        } else {
            if (g3Var.g().getVisibility() != 0) {
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(multiTalkMainUI, 2, 3, false);
                o3Var.w(multiTalkMainUI.getResources().getString(R.string.vi));
                o3Var.v(1);
                o3Var.x(Color.parseColor("#07C160"));
                o3Var.i(R.layout.cia);
                o3Var.F = new s2(o3Var, g3Var);
                o3Var.A();
            } else {
                View viewG = g3Var.g();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewG, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "onScreenCastClicked", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewG, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "onScreenCastClicked", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(multiTalkMainUI, 1, 3, false);
                o3Var2.m(multiTalkMainUI.getResources().getString(R.string.sg), multiTalkMainUI.getResources().getString(R.string.ibn));
                o3Var2.u(Color.parseColor("#07C160"));
                o3Var2.o(0);
                o3Var2.i(R.layout.cia);
                t2 t2Var = new t2(o3Var2);
                u2 u2Var = new u2(o3Var2, g3Var);
                o3Var2.D = t2Var;
                o3Var2.E = u2Var;
                o3Var2.A();
            }
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().a(35);
            com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("mmkv_screen_project_info");
            kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
            r4VarH.putBoolean("screen_project_has_been_educated", true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic$checkScreenProjector$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
