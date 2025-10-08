package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f148525d;

    public n1(RemittanceBaseUI remittanceBaseUI, Runnable runnable) {
        this.f148525d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f148525d.run();
    }
}
