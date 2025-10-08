package com.tencent.mm.ui;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ha implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f195631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f195632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y9 f195633f;

    public ha(y9 y9Var, Runnable runnable, Runnable runnable2) {
        this.f195633f = y9Var;
        this.f195631d = runnable;
        this.f195632e = runnable2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        y9 y9Var = this.f195633f;
        if (jElapsedRealtime - y9Var.f199256q0 < 300) {
            Runnable runnable = this.f195631d;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            Runnable runnable2 = this.f195632e;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
        y9Var.f199256q0 = SystemClock.elapsedRealtime();
        ie0.a.h(this, "com/tencent/mm/ui/MMActivityController$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
