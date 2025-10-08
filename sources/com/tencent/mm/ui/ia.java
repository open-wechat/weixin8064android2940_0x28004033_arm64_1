package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ia implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f195747d;

    public ia(y9 y9Var, Runnable runnable) {
        this.f195747d = runnable;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Runnable runnable = this.f195747d;
        if (runnable != null) {
            runnable.run();
        }
        ie0.a.h(this, "com/tencent/mm/ui/MMActivityController$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
