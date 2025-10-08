package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r8 f194152d;

    /* renamed from: e */
    public final /* synthetic */ int f194153e;

    /* renamed from: f */
    public final /* synthetic */ u8 f194154f;

    public p8(r8 r8Var, int i16, u8 u8Var) {
        this.f194152d = r8Var;
        this.f194153e = i16;
        this.f194154f = u8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/RecentForwardConverter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t8 t8Var = this.f194152d.f194211e;
        if (t8Var != null) {
            t8Var.a(this.f194153e, this.f194154f.f194260d.f194270a);
        }
        ie0.a.h(this, "com/tencent/mm/ui/contact/RecentForwardConverter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
