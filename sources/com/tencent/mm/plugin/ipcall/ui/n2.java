package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes4.dex */
public class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f134471d;

    public n2(o2 o2Var) {
        this.f134471d = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f134471d.f134497d.f134162f) {
            this.f134471d.f134497d.f134162f.onNotifyChange(null, null);
        }
    }
}
