package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f198446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f198447e;

    public i0(i1 i1Var, int i16) {
        this.f198447e = i1Var;
        this.f198446d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i1 i1Var = this.f198447e;
        if (i1Var.f198481w != null) {
            int size = i1Var.P.size();
            int i16 = this.f198446d;
            if (i16 < size) {
                i1Var.f198481w.onMMMenuItemSelected(i1Var.P.getItem(i16), i16);
            }
        }
        if (!i1Var.L1) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
