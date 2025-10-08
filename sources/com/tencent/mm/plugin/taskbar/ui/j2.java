package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public final class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f162727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f162728e;

    public j2(o2 o2Var, boolean z16) {
        this.f162727d = o2Var;
        this.f162728e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a2 a2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "do reload data", null);
        if (!this.f162727d.f162769s) {
            this.f162727d.f162769s = true;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_comm_use_new, 0) == 1) {
            this.f162727d.d(false, 7);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "not support load common used data", null);
        }
        this.f162727d.d(false, 1);
        this.f162727d.d(false, 2);
        c44.k kVar = (c44.k) this.f162727d.f162764n.get(4);
        if (kVar != null) {
            this.f162727d.c(kVar);
        }
        if (!this.f162728e || (a2Var = this.f162727d.f162751a) == null) {
            return;
        }
        TaskBarView taskBarView = (TaskBarView) a2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onDataUpdated", null);
        taskBarView.f162635r2 = true;
        taskBarView.post(taskBarView.R2);
        taskBarView.l1();
    }
}
