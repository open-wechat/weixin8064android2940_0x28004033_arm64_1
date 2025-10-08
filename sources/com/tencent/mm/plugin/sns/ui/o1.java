package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p1 f160059d;

    public o1(p1 p1Var) {
        this.f160059d = p1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.BizCardWidget$initView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/BizCardWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$handleClick", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        p1 p1Var = this.f160059d;
        p1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("handleClick", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        nt0.i2 i2VarC = nt0.k2.d().c(p1Var.K, true);
        boolean zA = i2VarC.a("_DATA_CENTER_ITEM_SHOW_TYPE");
        MMActivity mMActivity = p1Var.G0;
        if (zA) {
            int iE = i2VarC.e("_DATA_CENTER_ITEM_SHOW_TYPE", -1);
            ((xb0.f4) ((yb0.l3) bv4.n0.c(yb0.l3.class))).getClass();
            com.tencent.mm.sdk.platformtools.m6 m6Var = com.tencent.mm.pluginsdk.ui.tools.z8.f181549a;
            Intent intent = new Intent();
            str = "com.tencent.mm.plugin.sns.ui.BizCardWidget$initView$1";
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
            String str2 = p1Var.f158090g;
            ((rj1.f0) uVar).getClass();
            if (!((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(p1Var.G0, rn0.f0.a(str2, 2, 10000, iCurrentTimeMillis), iE, true, 2, 10000, intent)) {
                intent.putExtra("rawUrl", p1Var.f158090g);
                oq4.l.j(mMActivity, "webview", ".ui.tools.WebViewUI", intent, null);
            }
            SnsMethodCalculate.markEndTimeMs("handleClick", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        } else {
            str = "com.tencent.mm.plugin.sns.ui.BizCardWidget$initView$1";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LinkWidget", "adlink url " + p1Var.f158090g, null);
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", p1Var.f158090g);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent2, mMActivity);
            SnsMethodCalculate.markEndTimeMs("handleClick", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        }
        SnsMethodCalculate.markEndTimeMs("access$handleClick", "com.tencent.mm.plugin.sns.ui.BizCardWidget");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/BizCardWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", str);
    }
}
