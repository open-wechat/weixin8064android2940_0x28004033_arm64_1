package com.tencent.mm.ui.contact;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f193707d;

    public c6(ModRemarkNameUI modRemarkNameUI) {
        this.f193707d = modRemarkNameUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ModRemarkNameUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ModRemarkNameUI.M6(this.f193707d, 2);
        ie0.a.h(this, "com/tencent/mm/ui/contact/ModRemarkNameUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
