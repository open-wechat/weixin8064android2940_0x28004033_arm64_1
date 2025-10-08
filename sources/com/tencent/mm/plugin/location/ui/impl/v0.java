package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136233d;

    public v0(w1 w1Var) {
        this.f136233d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var = this.f136233d;
        int i16 = w1Var.f136256r1;
        w1Var.f136256r1 = w1Var.f136254q1.getHeight();
        View view = w1Var.f136254q1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$14", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
