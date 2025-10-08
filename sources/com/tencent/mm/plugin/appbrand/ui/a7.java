package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class a7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f84280d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f84281e;

    /* renamed from: f */
    public final /* synthetic */ b7 f84282f;

    public a7(b7 b7Var, View view, ViewGroup viewGroup) {
        this.f84282f = b7Var;
        this.f84280d = view;
        this.f84281e = viewGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f84280d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandRuntimeRestartLoadingSplash$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/AppBrandRuntimeRestartLoadingSplash$1$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f84281e.removeView(this.f84280d);
        di5.a aVar = this.f84282f.f84343d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
