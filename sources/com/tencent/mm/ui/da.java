package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class da implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f195397d;

    public da(y9 y9Var) {
        this.f195397d = y9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f195397d.f199226b0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/MMActivityController$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
