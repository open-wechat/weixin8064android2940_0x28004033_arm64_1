package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class d5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e5 f188861d;

    public d5(e5 e5Var) {
        this.f188861d = e5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e5 e5Var = this.f188861d;
        e5Var.f188881a.finish();
        if (e5Var.f188881a.isVASValid()) {
            return;
        }
        e5Var.f188881a.overridePendingTransition(0, 0);
    }
}
