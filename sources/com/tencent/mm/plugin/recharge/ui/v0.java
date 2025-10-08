package com.tencent.mm.plugin.recharge.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.ListViewInScrollView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f146020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f146021e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f146022f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ListViewInScrollView f146023g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f146024h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f146025i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f146026m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ListViewInScrollView f146027n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ TextView f146028o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ RechargeUI f146029p;

    public v0(RechargeUI rechargeUI, View view, TextView textView, int i16, ListViewInScrollView listViewInScrollView, View view2, TextView textView2, int i17, ListViewInScrollView listViewInScrollView2, TextView textView3) {
        this.f146029p = rechargeUI;
        this.f146020d = view;
        this.f146021e = textView;
        this.f146022f = i16;
        this.f146023g = listViewInScrollView;
        this.f146024h = view2;
        this.f146025i = textView2;
        this.f146026m = i17;
        this.f146027n = listViewInScrollView2;
        this.f146028o = textView3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recharge/ui/RechargeUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f146020d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recharge/ui/RechargeUI$16", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/recharge/ui/RechargeUI$16", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146021e.setTextColor(this.f146022f);
        this.f146023g.setVisibility(0);
        View view3 = this.f146024h;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/recharge/ui/RechargeUI$16", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/recharge/ui/RechargeUI$16", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f146025i.setTextColor(this.f146026m);
        this.f146027n.setVisibility(8);
        int count = this.f146029p.f145914q.getCount();
        TextView textView = this.f146028o;
        if (count == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recharge/ui/RechargeUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
