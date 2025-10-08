package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162801d;

    public s1(TaskBarView taskBarView) {
        this.f162801d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "doReloadData", null);
        int i16 = TaskBarView.W2;
        TaskBarView taskBarView = this.f162801d;
        taskBarView.u1();
        if (taskBarView.C) {
            taskBarView.f162630m2 = true;
        }
        if (taskBarView.getRecyclerView().D0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "isComputingLayout not update", null);
            taskBarView.f162635r2 = true;
        } else {
            taskBarView.W1.m();
            taskBarView.f162627j2.notifyDataSetChanged();
            taskBarView.f162635r2 = false;
        }
    }
}
