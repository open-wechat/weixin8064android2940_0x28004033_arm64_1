package com.tencent.mm.ui.tools;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FilterImageView f197356d;

    public q2(FilterImageView filterImageView) {
        this.f197356d = filterImageView;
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
        ie0.a.b("com/tencent/mm/ui/tools/FilterImageView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        FilterImageView filterImageView = this.f197356d;
        s2 s2Var = filterImageView.f196827n;
        s2Var.f197400d = i16;
        s2Var.notifyDataSetChanged();
        try {
            u2 u2Var = FilterImageView.f196819r[i16];
            filterImageView.f196828o = u2Var.f197440f;
            FilterImageView.a(filterImageView, u2Var.f197436b, u2Var.f197437c, u2Var.f197438d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilterView", e16.toString(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FilterView", e16, "", new Object[0]);
        } catch (OutOfMemoryError e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FilterView", e17.toString(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FilterView", e17, "", new Object[0]);
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/FilterImageView$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
