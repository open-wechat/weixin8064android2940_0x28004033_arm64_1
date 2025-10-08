package com.tencent.mm.ui.contact;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class u5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194257d;

    public u5(ModRemarkNameUI modRemarkNameUI) {
        this.f194257d = modRemarkNameUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ModRemarkNameUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ModRemarkNameUI.f193541s1;
        ModRemarkNameUI modRemarkNameUI = this.f194257d;
        modRemarkNameUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) modRemarkNameUI.getContext(), 1, true);
        i1Var.f198461i = new y5(modRemarkNameUI);
        i1Var.f198469q = new z5(modRemarkNameUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/ui/contact/ModRemarkNameUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
