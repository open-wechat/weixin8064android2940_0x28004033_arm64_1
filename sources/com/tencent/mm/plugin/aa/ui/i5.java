package com.tencent.mm.plugin.aa.ui;

/* loaded from: classes7.dex */
public class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68492e;

    public i5(LaunchAAUI launchAAUI, int i16) {
        this.f68492e = launchAAUI;
        this.f68491d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f68492e.H1.smoothScrollBy(0, this.f68491d);
    }
}
