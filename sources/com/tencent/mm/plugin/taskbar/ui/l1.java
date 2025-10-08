package com.tencent.mm.plugin.taskbar.ui;

/* loaded from: classes9.dex */
public class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f162738d;

    /* renamed from: e */
    public final /* synthetic */ TaskBarView f162739e;

    public l1(TaskBarView taskBarView, int i16) {
        this.f162739e = taskBarView;
        this.f162738d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        TaskBarView taskBarView = this.f162739e;
        androidx.recyclerview.widget.c2 adapter = taskBarView.getAdapter();
        int i16 = TaskBarView.W2;
        adapter.notifyItemChanged(taskBarView.Y1.indexOf(Integer.valueOf(this.f162738d)), Boolean.TRUE);
    }
}
