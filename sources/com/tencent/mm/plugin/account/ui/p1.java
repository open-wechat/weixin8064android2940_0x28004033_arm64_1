package com.tencent.mm.plugin.account.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GateWayMobileUI f69752d;

    public p1(GateWayMobileUI gateWayMobileUI) {
        this.f69752d = gateWayMobileUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/GateWayMobileUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = GateWayMobileUI.f69032o;
        GateWayMobileUI gateWayMobileUI = this.f69752d;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(gateWayMobileUI.getContext(), 1, 0, true);
        gateWayMobileUI.f69039n = o3Var;
        o3Var.m(gateWayMobileUI.getResources().getString(R.string.sg), gateWayMobileUI.getResources().getString(R.string.ww));
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = gateWayMobileUI.f69039n;
        if (o3Var2 != null) {
            o3Var2.o(0);
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = gateWayMobileUI.f69039n;
        if (o3Var3 != null) {
            o3Var3.u(gateWayMobileUI.getResources().getColor(R.color.a0c));
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var4 = gateWayMobileUI.f69039n;
        if (o3Var4 != null) {
            s1 s1Var = new s1(gateWayMobileUI);
            t1 t1Var = new t1(gateWayMobileUI);
            o3Var4.D = s1Var;
            o3Var4.E = t1Var;
        }
        if (o3Var4 != null) {
            LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(gateWayMobileUI);
            com.tencent.mm.ui.widget.dialog.o3 o3Var5 = gateWayMobileUI.f69039n;
            View view2 = o3Var5 != null ? o3Var5.f198538g : null;
            View viewInflate = layoutInflaterB.inflate(R.layout.duo, view2 instanceof ViewGroup ? (ViewGroup) view2 : null, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.rqc);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.rq9);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.rq8);
            LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.rqa);
            CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(R.id.rq_);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.rqb);
            gateWayMobileUI.f69037i = false;
            gateWayMobileUI.f69038m = false;
            oj.p0(textView.getPaint());
            linearLayout.setOnClickListener(new u1(gateWayMobileUI, checkBox));
            linearLayout2.setOnClickListener(new v1(gateWayMobileUI, checkBox2));
            textView2.setText(gateWayMobileUI.getString(R.string.msn, gateWayMobileUI.K6().get(0)));
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = gateWayMobileUI.getContext();
            int iIntValue = ((Number) ((oh5.n) gateWayMobileUI.f69036h).getValue()).intValue();
            String str = iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "" : "https://e.189.cn/sdk/agreement/show.do?order=2&type=main&appKey=&hidetop=true&returnUrl=" : "https://opencloud.wostore.cn/authz/resource/html/disclaimer.html?fromsdk=true" : "https://wap.cmpassport.com/resources/html/contract.html";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GateWayMobileUI", "get Link: ".concat(str), null);
            List listK = ph5.c0.k(str);
            String string = gateWayMobileUI.getString(R.string.msn, gateWayMobileUI.K6().get(0));
            List listK6 = gateWayMobileUI.K6();
            Boolean bool = Boolean.TRUE;
            ((w90.e) xVar).getClass();
            com.tencent.mm.pluginsdk.ui.span.a0.v(context, listK, string, listK6, bool, textView2, true, null);
            o3Var4.j(viewInflate);
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var6 = gateWayMobileUI.f69039n;
        if (o3Var6 != null) {
            o3Var6.A();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/GateWayMobileUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
