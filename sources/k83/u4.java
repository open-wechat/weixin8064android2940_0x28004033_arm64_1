package k83;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class u4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a5 f287651d;

    public u4(a5 a5Var) {
        this.f287651d = a5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.multitalk.model.u0.f141338d++;
        a5 a5Var = this.f287651d;
        a5Var.getClass();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        MultiTalkMainUI multiTalkMainUI = a5Var.f287289d;
        AppCompatActivity context = multiTalkMainUI.getContext();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(context, "android.permission.CAMERA", 22, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "summerper checkPermission checkcamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), multiTalkMainUI.getContext());
        MultiTalkControlIconLayout multiTalkControlIconLayout = a5Var.f287307y;
        if (!zA) {
            multiTalkControlIconLayout.setChecked(false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(220L, 26L, 1L, false);
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!com.tencent.mm.plugin.multitalk.model.e3.sa().y()) {
            multiTalkControlIconLayout.setChecked(false);
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!com.tencent.mm.plugin.multitalk.model.e3.sa().z()) {
            multiTalkControlIconLayout.setChecked(false);
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.w4.s(multiTalkMainUI)) {
            wv0.i.b(multiTalkMainUI, R.string.wu, null);
            multiTalkControlIconLayout.setChecked(false);
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        long jA = com.tencent.mm.plugin.multitalk.model.o2.a();
        if (jA > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "onClickVideoAction, isOverLoadFail is true! videoWaitMills:%s", Long.valueOf(jA));
            int iCeil = (int) Math.ceil(jA / 1000.0f);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            co.a.makeText(context2, context2.getString(R.string.h2n, Integer.valueOf(iCeil)), 0).show();
            multiTalkControlIconLayout.setChecked(false);
            ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        r83.g gVar = r83.g.f343355a;
        boolean zA2 = multiTalkControlIconLayout.a();
        r83.f fVar = r83.g.f343373s;
        if (zA2) {
            fVar.b();
            r83.g.f343370p = true;
        } else {
            fVar.a();
        }
        if (multiTalkControlIconLayout.a()) {
            a5Var.u(false);
            com.tencent.mm.plugin.multitalk.model.e3.sa().getClass();
            ((com.tencent.mm.plugin.multitalk.model.r3) com.tencent.mm.plugin.multitalk.model.e3.sa().r()).a(true);
            com.tencent.mm.plugin.multitalk.model.u0.a(5);
            com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
            i4Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: onCameraStart", null);
            i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.n3(i4Var));
            com.tencent.mm.plugin.multitalk.model.e3.Ca().getClass();
        } else {
            a5Var.v(false);
            com.tencent.mm.plugin.multitalk.model.e3.sa().Z(1, com.tencent.mm.plugin.multitalk.model.e3.sa().f141358m);
            com.tencent.mm.plugin.multitalk.model.u0.a(6);
            com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.F();
            com.tencent.mm.plugin.multitalk.model.e3.Ca().getClass();
        }
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().m().j()) {
            String str = com.tencent.mm.plugin.multitalk.model.e3.sa().f141370t.f67482d;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkTalkingUILogic$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
