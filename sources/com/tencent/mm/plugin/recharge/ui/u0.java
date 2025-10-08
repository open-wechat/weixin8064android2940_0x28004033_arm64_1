package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.ListViewInScrollView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f146009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f146010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f146011f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ListViewInScrollView f146012g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f146013h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f146014i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f146015m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ListViewInScrollView f146016n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TextView f146017o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146018p;

    public u0(RechargeUI rechargeUI, View view, TextView textView, int i16, ListViewInScrollView listViewInScrollView, View view2, TextView textView2, int i17, ListViewInScrollView listViewInScrollView2, TextView textView3) {
        this.f146018p = rechargeUI;
        this.f146009d = view;
        this.f146010e = textView;
        this.f146011f = i16;
        this.f146012g = listViewInScrollView;
        this.f146013h = view2;
        this.f146014i = textView2;
        this.f146015m = i17;
        this.f146016n = listViewInScrollView2;
        this.f146017o = textView3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f146009d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recharge/ui/RechargeUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recharge/ui/RechargeUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146010e.setTextColor(this.f146011f);
        this.f146012g.setVisibility(0);
        View view3 = this.f146013h;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/recharge/ui/RechargeUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/recharge/ui/RechargeUI$15", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146014i.setTextColor(this.f146015m);
        this.f146016n.setVisibility(8);
        int count = this.f146018p.f145913p.getCount();
        TextView textView = this.f146017o;
        if (count == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
