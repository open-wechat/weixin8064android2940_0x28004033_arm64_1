package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class v9 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ w9 f197467d;

    public v9(w9 w9Var) {
        this.f197467d = w9Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ShowImageUI$ImageAdapter$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ShowImageUI showImageUI = this.f197467d.f197496n;
        if (showImageUI.f196948h) {
            showImageUI.f196957t = 1;
            showImageUI.Q6();
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/tools/ShowImageUI$ImageAdapter$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
