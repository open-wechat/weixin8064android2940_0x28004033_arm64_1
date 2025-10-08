package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ia implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f193893d;

    /* renamed from: e */
    public final /* synthetic */ ka f193894e;

    public ia(ka kaVar, Activity activity) {
        this.f193894e = kaVar;
        this.f193893d = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$AddTooManyMembersTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ka kaVar = this.f193894e;
        kaVar.f194062d = true;
        kaVar.b(this.f193893d);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$AddTooManyMembersTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
