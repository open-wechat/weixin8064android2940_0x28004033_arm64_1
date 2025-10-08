package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes8.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162711d;

    public g1(TaskBarView taskBarView) {
        this.f162711d = taskBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        i44.m mVar = this.f162711d.f162624g2;
        if (mVar != null) {
            mVar.s();
        }
    }
}
