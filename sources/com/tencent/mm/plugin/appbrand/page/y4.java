package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f82185d;

    public y4(l5 l5Var, View view) {
        this.f82185d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f82185d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/AppBrandPageContainerWC$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/AppBrandPageContainerWC$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f82185d;
        if (view2.getParent() instanceof ViewGroup) {
            ((ViewGroup) view2.getParent()).removeView(view2);
        }
    }
}
