package com.tencent.mm.plugin.taskbar.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s0 f162789d;

    public r0(s0 s0Var) {
        this.f162789d = s0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s0 s0Var = this.f162789d;
        View view = s0Var.f162792d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer$6$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer$6$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        s0Var.f162800o.C.setAlpha(1.0f);
    }
}
