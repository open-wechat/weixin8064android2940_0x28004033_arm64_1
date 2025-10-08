package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f162820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162821e;

    public t1(TaskBarView taskBarView, int i16) {
        this.f162821e = taskBarView;
        this.f162820d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f162821e.f162627j2.notifyItemRemoved(this.f162820d);
    }
}
