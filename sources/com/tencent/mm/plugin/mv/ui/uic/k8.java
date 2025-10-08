package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f142445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j8 f142446e;

    public k8(View view, j8 j8Var) {
        this.f142445d = view;
        this.f142446e = j8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f142445d;
        int i16 = this.f142446e.f142414d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord$hide$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/uic/VisibleRecord$hide$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
