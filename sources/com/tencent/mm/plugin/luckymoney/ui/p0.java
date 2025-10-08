package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.e5 f138653d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138654e;

    public p0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI, com.tencent.mm.plugin.luckymoney.model.e5 e5Var) {
        this.f138654e = luckyMoneyBusiReceiveUI;
        this.f138653d = e5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138654e;
        View view2 = luckyMoneyBusiReceiveUI.f137326t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyBusiReceiveUI.f137332z.setVisibility(8);
        View view3 = luckyMoneyBusiReceiveUI.f137324r;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        com.tencent.mm.plugin.luckymoney.model.e5 e5Var = this.f138653d;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var = e5Var.f136595r;
        luckyMoneyBusiReceiveUI.f137331y.setText((d0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(d0Var.f136556f)) ? luckyMoneyBusiReceiveUI.getString(R.string.gny) : e5Var.f136595r.f136556f);
        luckyMoneyBusiReceiveUI.f137330x.setText(e5Var.f136592o);
        View view4 = luckyMoneyBusiReceiveUI.f137329w;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyBusiReceiveUI.f137331y.setOnClickListener(new n0(this));
        com.tencent.mm.plugin.luckymoney.model.z4.B(luckyMoneyBusiReceiveUI.f137326t, new o0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
