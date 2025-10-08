package com.tencent.mm.plugin.product.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class p implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdapterView.OnItemClickListener f144520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f144521e;

    public p(AdapterView.OnItemClickListener onItemClickListener, q qVar) {
        this.f144520d = onItemClickListener;
        this.f144521e = qVar;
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
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallListDialog$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        AdapterView.OnItemClickListener onItemClickListener = this.f144520d;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i16, j16);
        }
        q qVar = this.f144521e;
        qVar.f144529g = i16;
        qVar.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallListDialog$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
