package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162790d;

    public r1(TaskBarView taskBarView) {
        this.f162790d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskBarView taskBarView = this.f162790d;
        if (taskBarView.f162622e2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkWeAppSectionData recent: %d", Integer.valueOf(taskBarView.W1.f162757g.size()));
            taskBarView.f162622e2.setDataList(taskBarView.W1.f162757g);
        }
        if (taskBarView.f162623f2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkWeAppSectionData my: %d", Integer.valueOf(taskBarView.W1.f162758h.size()));
            taskBarView.f162623f2.setDataList(taskBarView.W1.f162758h);
        }
        if (taskBarView.f162624g2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkWeAppSectionData common used: %d", Integer.valueOf(taskBarView.W1.f162759i.size()));
            int showCount = taskBarView.f162624g2.getShowCount();
            taskBarView.f162624g2.setDataList(taskBarView.W1.f162759i);
            if (taskBarView.B2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "do fadeInOut Item Animation", null);
                taskBarView.f162624g2.q(showCount);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "checkWeAppSectionData force update commonused weapp isHeaderOpen:%b", Boolean.valueOf(taskBarView.f162633p2));
            }
        }
    }
}
