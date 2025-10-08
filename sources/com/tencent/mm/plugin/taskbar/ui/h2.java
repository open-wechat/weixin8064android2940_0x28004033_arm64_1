package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes9.dex */
public final class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f162720d;

    public h2(o2 o2Var) {
        this.f162720d = o2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o2 o2Var = this.f162720d;
        synchronized (o2Var) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "removeExceedData %d", Integer.valueOf(o2Var.f162765o.size()));
            for (MultiTaskInfo multiTaskInfo : o2Var.f162765o) {
                ((x34.e0) bv4.n0.c(x34.e0.class)).ma(multiTaskInfo);
                ((x34.e0) ((x34.s) bv4.n0.c(x34.s.class))).ya(multiTaskInfo.field_id, false, 4);
                o2Var.g(multiTaskInfo, 0, 2, 4);
            }
            o2Var.f162765o.clear();
        }
    }
}
