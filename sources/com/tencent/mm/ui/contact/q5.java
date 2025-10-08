package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class q5 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194191d;

    public q5(ModRemarkNameUI modRemarkNameUI) {
        this.f194191d = modRemarkNameUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ModRemarkNameUI$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(this.f194191d.getContext(), view);
        rVar.f316747u = new o5(this);
        rVar.f316750x = new p5(this);
        rVar.m();
        ie0.a.i(false, this, "com/tencent/mm/ui/contact/ModRemarkNameUI$12", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
