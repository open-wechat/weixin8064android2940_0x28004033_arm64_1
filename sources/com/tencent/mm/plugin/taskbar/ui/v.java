package com.tencent.mm.plugin.taskbar.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final v f162826d = new v();

    @Override // java.lang.Runnable
    public final void run() {
        o2 o2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "received myWeAppOnStorageChangeListener", null);
        WeakReference weakReference = w.f162830d;
        if (weakReference == null || (o2Var = (o2) weakReference.get()) == null) {
            return;
        }
        o2Var.d(true, 2);
    }
}
