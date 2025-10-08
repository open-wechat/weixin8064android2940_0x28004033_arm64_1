package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class xv {
    public static void a(Context context, final DialogInterface.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("showWelComePage", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
        if (nt0.b2.X()) {
            SnsMethodCalculate.markStartTimeMs("HalfBottomDialog", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
            final com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0, true);
            o3Var.i(R.layout.dpg);
            o3Var.v(0);
            o3Var.w(is4.a.r(context, R.string.f46425vi));
            o3Var.F = new com.tencent.mm.ui.widget.dialog.l3() { // from class: com.tencent.mm.plugin.sns.ui.xv$$a
                @Override // com.tencent.mm.ui.widget.dialog.l3
                public final void a() {
                    SnsMethodCalculate.markStartTimeMs("lambda$HalfBottomDialog$0", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
                    o3Var.z();
                    SnsMethodCalculate.markEndTimeMs("lambda$HalfBottomDialog$0", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
                }
            };
            o3Var.l(new com.tencent.mm.ui.widget.dialog.m3() { // from class: com.tencent.mm.plugin.sns.ui.xv$$b
                @Override // com.tencent.mm.ui.widget.dialog.m3
                public final void dismiss() {
                    SnsMethodCalculate.markStartTimeMs("lambda$HalfBottomDialog$1", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
                    rg0.j1.i();
                    int iJ1 = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(68385, null), 0) + 1;
                    rg0.j1.i();
                    rg0.j1.u().d().w(68385, Integer.valueOf(iJ1));
                    onClickListener.onClick(null, 0);
                    SnsMethodCalculate.markEndTimeMs("lambda$HalfBottomDialog$1", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
                }
            });
            o3Var.A();
            SnsMethodCalculate.markEndTimeMs("HalfBottomDialog", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
        } else {
            SnsMethodCalculate.markStartTimeMs("AlertDialog", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198315a = c05.b.a(context).getString(R.string.jhb);
            aVar.f198335s = context.getString(R.string.jhc) + "\n\n" + context.getString(R.string.jhd);
            aVar.f198338v = c05.b.a(context).getString(R.string.l_e);
            aVar.E = onClickListener;
            aVar.H = new yv();
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
            SnsMethodCalculate.markEndTimeMs("AlertDialog", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
        }
        SnsMethodCalculate.markEndTimeMs("showWelComePage", "com.tencent.mm.plugin.sns.ui.SnsWelcomeUI");
    }
}
