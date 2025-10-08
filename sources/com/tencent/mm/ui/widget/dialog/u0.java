package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import tw4.h4;
import tw4.t4;
import tw4.v5;

/* loaded from: classes6.dex */
public class u0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198607d;

    public u0(i1 i1Var) {
        this.f198607d = i1Var;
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
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        i1 i1Var = this.f198607d;
        if (i16 >= i1Var.M.size()) {
            ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        h4 h4Var = (h4) ((ArrayList) i1Var.M.f367632d).get(i16);
        if (h4Var != null && h4Var.f367662r) {
            ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 < i1Var.M.size() && (t4Var = i1Var.f198477u) != null) {
            t4Var.onMMMenuItemSelected(i1Var.M.getItem(i16), i16);
        }
        boolean z16 = ((h4Var instanceof v5) && (((v5) h4Var).I || i16 == i1Var.M.size() - 1)) ? false : true;
        if (!i1Var.L1 && z16) {
            i1Var.t();
        }
        i1Var.N1 = true;
        i1Var.f198462l1.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$7", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
