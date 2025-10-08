package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f162786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162787e;

    public q1(TaskBarView taskBarView, int i16) {
        this.f162787e = taskBarView;
        this.f162786d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskBarView taskBarView = this.f162787e;
        i44.n0 n0Var = taskBarView.f162622e2;
        int i16 = this.f162786d;
        if (n0Var != null && i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onDataUpdated WeAppSectionData recent: %d", Integer.valueOf(taskBarView.W1.f162757g.size()));
            taskBarView.f162622e2.setDataList(taskBarView.W1.f162757g);
        }
        if (taskBarView.f162623f2 != null && i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onDataUpdated WeAppSectionData my: %d", Integer.valueOf(taskBarView.W1.f162758h.size()));
            taskBarView.f162623f2.setDataList(taskBarView.W1.f162758h);
        }
        if (taskBarView.f162624g2 == null || i16 != 7) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onDataUpdated WeAppSectionData common used: %d", Integer.valueOf(taskBarView.W1.f162759i.size()));
        int showCount = taskBarView.f162624g2.getShowCount();
        taskBarView.f162624g2.setDataList(taskBarView.W1.f162759i);
        if (taskBarView.B2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "do fadeInOut Item Animation", null);
            taskBarView.f162624g2.q(showCount);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onDataUpdated force update commonused weapp isHeaderOpen:%b", Boolean.valueOf(taskBarView.f162633p2));
            if (taskBarView.f162633p2) {
                TaskBarView.f1(taskBarView, taskBarView.D2);
            }
        }
    }
}
