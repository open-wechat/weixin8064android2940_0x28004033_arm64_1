package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.HardTouchableLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f96208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f96209f;

    public a0(u0 u0Var, TextView textView, TextView textView2) {
        this.f96207d = u0Var;
        this.f96208e = textView;
        this.f96209f = textView2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$initDrawerHeader$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        u0 u0Var = this.f96207d;
        o55.r rVar = new o55.r(u0Var.getContext(), view);
        rVar.f316747u = new x(u0Var);
        TextView textView = this.f96209f;
        TextView textView2 = this.f96208e;
        rVar.f316750x = new y(textView, textView2, u0Var);
        rVar.L = new z(textView2, u0Var, textView);
        textView2.setBackgroundColor(u0Var.getContext().getResources().getColor(R.color.BW_0_Alpha_0_0_5));
        textView.setBackgroundColor(u0Var.getContext().getResources().getColor(R.color.BW_0_Alpha_0_0_5));
        int i16 = HardTouchableLayout.f199991q;
        boolean zN = rVar.n(HardTouchableLayout.f199991q, HardTouchableLayout.f199992r);
        ie0.a.i(zN, this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$initDrawerHeader$8", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zN;
    }
}
