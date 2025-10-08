package com.tencent.mm.plugin.record.ui;

/* loaded from: classes7.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f146259d;

    public t(v vVar) {
        this.f146259d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecordMsgDetailUI recordMsgDetailUI = (RecordMsgDetailUI) this.f146259d.f146271a.get();
        if (recordMsgDetailUI != null) {
            recordMsgDetailUI.Z6();
        }
    }
}
