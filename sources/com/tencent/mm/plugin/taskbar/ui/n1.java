package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162747d;

    public n1(TaskBarView taskBarView) {
        this.f162747d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f162747d.setLayoutFrozen(false);
    }
}
