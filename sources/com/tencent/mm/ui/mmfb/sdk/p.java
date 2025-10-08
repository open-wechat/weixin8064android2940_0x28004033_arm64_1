package com.tencent.mm.ui.mmfb.sdk;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s f196080d;

    public p(s sVar) {
        this.f196080d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mmfb/sdk/FbDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s sVar = this.f196080d;
        sVar.f196086e.onCancel();
        sVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/ui/mmfb/sdk/FbDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
