package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes14.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201209d;

    public n0(RecyclerView recyclerView) {
        this.f201209d = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerView recyclerView = this.f201209d;
        if (!recyclerView.A || recyclerView.isLayoutRequested()) {
            return;
        }
        if (!recyclerView.f201042y) {
            recyclerView.requestLayout();
        } else if (recyclerView.D) {
            recyclerView.C = true;
        } else {
            recyclerView.n();
        }
    }
}
