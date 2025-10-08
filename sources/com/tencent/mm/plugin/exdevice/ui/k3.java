package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f93998d;

    public k3(n3 n3Var) {
        this.f93998d = n3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f93998d.notifyDataSetChanged();
    }
}
