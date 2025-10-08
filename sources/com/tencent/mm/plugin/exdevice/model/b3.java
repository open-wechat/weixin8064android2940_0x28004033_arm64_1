package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes7.dex */
public class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f93308d;

    public b3(c3 c3Var) {
        this.f93308d = c3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c3 c3Var = this.f93308d;
        if (c3Var.f93317b.f93359l.isShowing()) {
            c3Var.f93317b.f93359l.dismiss();
        }
    }
}
