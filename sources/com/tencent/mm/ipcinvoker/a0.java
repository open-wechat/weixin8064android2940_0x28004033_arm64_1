package com.tencent.mm.ipcinvoker;

import os4.j$$a;

/* loaded from: classes6.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64330d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f64331e;

    public a0(String str, Runnable runnable) {
        this.f64330d = str;
        this.f64331e = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        af0.c.b("IPC.IPCInvokeLogic", "getThreadPoolDelegate", new Object[0]);
        h hVar = y.f64470c;
        Runnable runnable = this.f64331e;
        String str = this.f64330d;
        if (str != null && !str.isEmpty() && hVar != null) {
            ((rd5.t0) ((j$$a) hVar).f322184a).h(runnable, str);
        } else {
            if (runnable == null) {
                return;
            }
            r0.a(runnable);
        }
    }
}
