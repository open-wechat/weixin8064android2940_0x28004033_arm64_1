package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class a2 extends com.tencent.mm.ui.widget.dialog.h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public View f148308d;

    /* renamed from: e, reason: collision with root package name */
    public int f148309e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f148310f;

    public a2(Context context) {
        super(context, R.style.f50318wh);
        this.f148309e = 0;
        View viewInflate = View.inflate(context, R.layout.ce9, null);
        this.f148308d = viewInflate;
        setContentView(viewInflate);
        ((Button) this.f148308d.findViewById(R.id.b5i)).setOnClickListener(this);
        ((Button) this.f148308d.findViewById(R.id.h87)).setOnClickListener(this);
    }

    public static a2 d(Context context, int i16, double d16, double d17, String str, double d18, double d19, String str2, View.OnClickListener onClickListener) {
        com.tencent.mm.sdk.platformtools.m2.j("RemittanceChargeDialog", "showCostDetail", null);
        a2 a2Var = new a2(context);
        a2Var.f148309e = i16;
        if (d17 == 0.0d) {
            com.tencent.mm.sdk.platformtools.m2.j("RemittanceChargeDialog", "showCostDetail ::: remian_fee = 0", null);
        }
        ((TextView) a2Var.findViewById(R.id.lx8)).setText(com.tencent.mm.wallet_core.ui.r1.m(d17));
        ((TextView) a2Var.findViewById(R.id.dij)).setText(com.tencent.mm.wallet_core.ui.r1.m(d18));
        if (d19 == 0.0d) {
            com.tencent.mm.sdk.platformtools.m2.e("RemittanceChargeDialog", "showCostDetail ::: transaction_costs = 0", null);
        }
        ((TextView) a2Var.findViewById(R.id.oiz)).setText(com.tencent.mm.wallet_core.ui.r1.m(d19));
        View viewFindViewById = a2Var.findViewById(R.id.f42903lv2);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceChargeDialog", "doShowCostDetail", "(Landroid/content/Context;DDLjava/lang/String;DDLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceChargeDialog", "doShowCostDetail", "(Landroid/content/Context;DDLjava/lang/String;DDLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            TextView textView = (TextView) a2Var.findViewById(R.id.f42907lw1);
            textView.setText(str2);
            textView.setVisibility(0);
        }
        View viewFindViewById2 = a2Var.findViewById(R.id.o_m);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceChargeDialog", "doShowCostDetail", "(Landroid/content/Context;DDLjava/lang/String;DDLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/RemittanceChargeDialog", "doShowCostDetail", "(Landroid/content/Context;DDLjava/lang/String;DDLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (onClickListener != null) {
            a2Var.f148310f = onClickListener;
            a2Var.findViewById(R.id.khs).setOnClickListener(new z1(a2Var));
        }
        a2Var.show();
        tw4.e1.a(context, a2Var);
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 10, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 1, 1);
        }
        return a2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceChargeDialog", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() != R.id.khs) {
            com.tencent.mm.sdk.platformtools.m2.j("RemittanceChargeDialog", "click cancel", null);
            dismiss();
        }
        if (view.getId() == R.id.b5i) {
            if (this.f148309e == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 11, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 2, 1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceChargeDialog", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
