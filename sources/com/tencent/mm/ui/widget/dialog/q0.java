package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import tw4.h4;
import tw4.t4;

/* loaded from: classes6.dex */
public class q0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f198566d;

    public q0(i1 i1Var) {
        this.f198566d = i1Var;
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
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        i1 i1Var = this.f198566d;
        if (i16 < i1Var.f198449J.size()) {
            h4 h4Var = (h4) ((ArrayList) i1Var.f198449J.f367632d).get(i16);
            if (h4Var == null || h4Var.f367662r) {
                ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            t4 t4Var = i1Var.f198469q;
            if (t4Var != null) {
                t4Var.onMMMenuItemSelected(h4Var, i16);
            } else {
                h4Var.c();
            }
        } else if (i1Var.K.size() > 0 && i16 < i1Var.f198449J.size() + i1Var.K.size()) {
            h4 h4Var2 = (h4) i1Var.K.getItem(i16 - i1Var.f198449J.size());
            if (h4Var2 == null || h4Var2.f367662r) {
                ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            t4 t4Var2 = i1Var.f198471r;
            if (t4Var2 != null) {
                t4Var2.onMMMenuItemSelected(h4Var2, i16);
            } else {
                h4Var2.c();
            }
        } else {
            if (!i1Var.Z1) {
                ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            i1Var.f198486y.a();
            c1 c1Var = i1Var.f198489z;
            if (c1Var != null) {
                c1Var.a();
            }
        }
        if (!i1Var.L1) {
            i1Var.t();
        }
        i1Var.N1 = true;
        i1Var.R1 = i16;
        i1Var.f198484x0.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
