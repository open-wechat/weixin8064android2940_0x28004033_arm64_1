package com.tencent.mm.plugin.taskbar.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class y1 implements yr.i {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f162852a;

    /* renamed from: b, reason: collision with root package name */
    public final int f162853b;

    public y1(TaskBarView taskBarView, int i16) {
        this.f162852a = null;
        this.f162853b = 0;
        this.f162852a = new WeakReference(taskBarView);
        this.f162853b = i16;
    }

    public void a(final boolean z16, final boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "stopLoading", null);
        WeakReference weakReference = this.f162852a;
        final TaskBarView taskBarView = weakReference != null ? (TaskBarView) weakReference.get() : null;
        if (taskBarView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TaskBarView", "stopLoading view is recycle", null);
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Boolean boolValueOf2 = Boolean.valueOf(z17);
        final int i16 = this.f162853b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "ljd stopLoading refreshImmediately:%b, dataCanUpdated:%b, dataRefreshType:%d", boolValueOf, boolValueOf2, Integer.valueOf(i16));
        taskBarView.post(new Runnable() { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarView$$b
            @Override // java.lang.Runnable
            public final void run() {
                TaskBarView taskBarView2 = taskBarView;
                i44.m mVar = taskBarView2.f162624g2;
                if (mVar != null) {
                    mVar.s();
                }
                boolean z18 = z16;
                taskBarView2.B2 = z18;
                taskBarView2.C2 = false;
                int i17 = i16;
                taskBarView2.D2 = i17;
                if (z18) {
                    taskBarView2.postDelayed(new h1(taskBarView2, i17), 1000L);
                } else if (z17) {
                    taskBarView2.C2 = true;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "need update common data after header close", null);
                }
            }
        });
    }
}
