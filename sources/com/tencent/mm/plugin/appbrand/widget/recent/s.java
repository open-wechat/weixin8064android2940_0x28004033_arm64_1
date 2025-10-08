package com.tencent.mm.plugin.appbrand.widget.recent;

import android.net.Uri;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.m7;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f86767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f86768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f86769f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f86770g;

    public s(t tVar, e1 e1Var, d1 d1Var, int i16) {
        this.f86770g = tVar;
        this.f86767d = e1Var;
        this.f86768e = d1Var;
        this.f86769f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCommonUsedTaskView$AppBrandCommonUsedItemViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f86770g;
        e1 e1Var = this.f86767d;
        if (e1Var != null) {
            ((m7) e1Var).a(view, tVar.f86774d);
        }
        d1 d1Var = this.f86768e;
        if (d1Var != null) {
            ((AppBrandTaskContainer) d1Var).d(6, tVar.f86774d.f86803a.f71954d, "" + this.f86769f, Uri.encode(tVar.f86774d.f86803a.f71968u.f71932f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCommonUsedTaskView$AppBrandCommonUsedItemViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
