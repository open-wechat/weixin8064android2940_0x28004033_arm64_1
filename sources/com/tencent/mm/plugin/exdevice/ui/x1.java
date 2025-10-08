package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes3.dex */
public class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceConnectedRouterStateView f94173d;

    public x1(ExdeviceConnectedRouterStateView exdeviceConnectedRouterStateView) {
        this.f94173d = exdeviceConnectedRouterStateView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f94173d.invalidate();
    }
}
