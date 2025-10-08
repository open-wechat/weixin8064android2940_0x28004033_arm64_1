package com.tencent.mm.plugin.taskbar.ui;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162726d;

    public j1(TaskBarView taskBarView) {
        this.f162726d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskBarView taskBarView = this.f162726d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(taskBarView, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarView$15", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        taskBarView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(taskBarView, "com/tencent/mm/plugin/taskbar/ui/TaskBarView$15", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        this.f162726d.setTranslationY(0.0f);
    }
}
