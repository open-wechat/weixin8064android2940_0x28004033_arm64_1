package pl3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g2 f328178d;

    public d2(g2 g2Var) {
        this.f328178d = g2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerFloatBallDebugUIC$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((vt.f0) ((wt.d0) bv4.n0.c(wt.d0.class))).getClass();
        com.tencent.mm.plugin.ball.service.j4 j4VarF = com.tencent.mm.plugin.ball.service.j4.f();
        j4VarF.getClass();
        com.tencent.mm.plugin.ball.service.j4.f87762r.clear();
        for (wt.b0 b0Var : wt.b0.values()) {
            com.tencent.mm.sdk.platformtools.r4.H(j4VarF.h()).remove("content_edu_" + b0Var.f416953d);
        }
        com.tencent.mm.plugin.ball.service.j4.f87763s.clear();
        com.tencent.mm.plugin.ball.service.j4.f87764t = null;
        com.tencent.mm.plugin.ball.service.j4.f87765u = null;
        for (wt.c0 c0Var : wt.c0.values()) {
            com.tencent.mm.sdk.platformtools.r4.H(j4VarF.h()).remove(j4VarF.e(c0Var));
        }
        com.tencent.mm.sdk.platformtools.r4.H(j4VarF.h()).remove("content_menu_clicked");
        com.tencent.mm.sdk.platformtools.r4.H(j4VarF.h()).remove("content_menu_all_not_show");
        co.a.makeText(this.f328178d.getContext(), "\u91cd\u7f6e\u6210\u529f", 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerFloatBallDebugUIC$onCreate$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
