package com.tencent.mm.plugin.taskbar.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a f162652d = new a();

    @Override // java.lang.Runnable
    public final void run() {
        o2 o2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "received CommonUsedWeAppOnStorageChangeListener", null);
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.wxapp_comm_use_new, 0) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "not support load common used data", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "ljd begin reloadData", null);
        WeakReference weakReference = b.f162658d;
        if (weakReference != null && (o2Var = (o2) weakReference.get()) != null) {
            o2Var.d(true, 7);
        }
        WeakReference weakReference2 = b.f162658d;
        o2 o2Var2 = weakReference2 != null ? (o2) weakReference2.get() : null;
        if (o2Var2 != null) {
            o2Var2.f162760j = System.currentTimeMillis();
        }
        WeakReference weakReference3 = b.f162658d;
        o2 o2Var3 = weakReference3 != null ? (o2) weakReference3.get() : null;
        if (o2Var3 != null) {
            o2Var3.f162763m = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "ljd end reloadData", null);
    }
}
