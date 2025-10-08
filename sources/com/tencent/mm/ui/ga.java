package com.tencent.mm.ui;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ga implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f195528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y9 f195529e;

    public ga(y9 y9Var, Runnable runnable) {
        this.f195529e = y9Var;
        this.f195528d = runnable;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        y9 y9Var = this.f195529e;
        if (jElapsedRealtime - y9Var.f199256q0 < 300) {
            this.f195528d.run();
        }
        y9Var.f199256q0 = SystemClock.elapsedRealtime();
        ie0.a.h(this, "com/tencent/mm/ui/MMActivityController$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
