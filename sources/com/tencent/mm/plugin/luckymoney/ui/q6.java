package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class q6 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t6 f138704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138705e;

    public q6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI, t6 t6Var) {
        this.f138705e = luckyMoneyMyRecordUI;
        this.f138704d = t6Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyMyRecordUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = this.f138705e;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = luckyMoneyMyRecordUI.I;
        if (g0Var != null && g0Var.isShowing()) {
            luckyMoneyMyRecordUI.I.dismiss();
        }
        t6 t6Var = this.f138704d;
        String str = (String) t6Var.f138825d.get(i16);
        t6Var.f138826e = i16;
        if (!str.equals(luckyMoneyMyRecordUI.D)) {
            luckyMoneyMyRecordUI.D = str;
            luckyMoneyMyRecordUI.f137470s.setText(luckyMoneyMyRecordUI.getString(R.string.gnd, str));
            luckyMoneyMyRecordUI.f137475x = 0;
            ((LinkedList) luckyMoneyMyRecordUI.f137476y).clear();
            ((HashMap) luckyMoneyMyRecordUI.A).clear();
            ArrayList arrayList2 = luckyMoneyMyRecordUI.f137477z;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            luckyMoneyMyRecordUI.N6();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(luckyMoneyMyRecordUI.f137462h == 1 ? 8 : 9), 0, 0, 0, 3, str);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyMyRecordUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
