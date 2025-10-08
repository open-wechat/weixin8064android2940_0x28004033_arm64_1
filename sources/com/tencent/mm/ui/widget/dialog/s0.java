package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import tw4.h4;
import tw4.t4;

/* loaded from: classes6.dex */
public class s0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198601d;

    public s0(i1 i1Var) {
        this.f198601d = i1Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        t4 t4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        i1 i1Var = this.f198601d;
        if (i16 >= i1Var.L.size()) {
            ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        h4 h4Var = (h4) ((ArrayList) i1Var.L.f367632d).get(i16);
        if (h4Var != null && h4Var.f367662r) {
            ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 < i1Var.L.size() && (t4Var = i1Var.f198475t) != null) {
            t4Var.onMMMenuItemSelected(i1Var.L.getItem(i16), i16);
        }
        if (!i1Var.L1) {
            i1Var.t();
        }
        i1Var.N1 = true;
        i1Var.f198487y0.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$5", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
