package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140624d;

    public t1(a2 a2Var) {
        this.f140624d = a2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a2 a2Var = this.f140624d;
        a2Var.f140479l.setFooterVisible(false);
        a2Var.f140479l.setActionBarVisible(false);
        a2Var.f140479l.setActivated(false);
        a2.a(a2Var, true);
    }
}
