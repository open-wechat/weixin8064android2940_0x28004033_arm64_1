package com.tencent.mm.plugin.taskbar.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final p2 f162781d = new p2();

    @Override // java.lang.Runnable
    public final void run() {
        o2 o2Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "received weAppOnStorageChangeListener", null);
        WeakReference weakReference = q2.f162788d;
        if (weakReference == null || (o2Var = (o2) weakReference.get()) == null) {
            return;
        }
        o2Var.d(true, 1);
    }
}
