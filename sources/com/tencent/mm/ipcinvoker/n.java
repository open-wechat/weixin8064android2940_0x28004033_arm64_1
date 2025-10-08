package com.tencent.mm.ipcinvoker;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f64374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f64375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f64376f;

    public n(q qVar, p pVar, String str) {
        this.f64376f = qVar;
        this.f64374d = pVar;
        this.f64375e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        af0.c.b("IPC.IPCBridgeManager", "on connect timeout(%s, tid : %s)", Integer.valueOf(this.f64374d.hashCode()), Long.valueOf(Thread.currentThread().getId()));
        if (this.f64374d.f64383c) {
            synchronized (this.f64374d) {
                if (this.f64374d.f64383c) {
                    this.f64374d.f64383c = false;
                    this.f64374d.notifyAll();
                    this.f64374d.f64384d = null;
                    synchronized (this.f64376f.f64390c) {
                        ((ConcurrentHashMap) this.f64376f.f64390c).remove(this.f64375e);
                    }
                }
            }
        }
    }
}
