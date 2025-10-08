package com.tencent.mm.plugin.record.ui;

/* loaded from: classes13.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgImageUI f146258d;

    public s1(RecordMsgImageUI recordMsgImageUI) {
        this.f146258d = recordMsgImageUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146258d.f146094m.notifyDataSetChanged();
    }
}
