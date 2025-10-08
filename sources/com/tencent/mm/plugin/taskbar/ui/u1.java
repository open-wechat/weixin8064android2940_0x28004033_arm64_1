package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f162824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TaskBarView f162825e;

    public u1(TaskBarView taskBarView, int i16) {
        this.f162825e = taskBarView;
        this.f162824d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f162825e.f162627j2.notifyItemChanged(this.f162824d);
    }
}
