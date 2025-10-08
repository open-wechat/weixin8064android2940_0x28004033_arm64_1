package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes8.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f162718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162719e;

    public h1(TaskBarView taskBarView, int i16) {
        this.f162719e = taskBarView;
        this.f162718d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskBarView taskBarView = this.f162719e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "ljd onDidReAppear isHeaderOpen:%b", Boolean.valueOf(taskBarView.f162633p2));
        if (taskBarView.f162633p2) {
            TaskBarView.f1(taskBarView, this.f162718d);
        }
    }
}
