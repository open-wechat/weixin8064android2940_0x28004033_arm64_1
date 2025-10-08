package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class xa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RefreshHelper$3 f195301d;

    public xa(RefreshHelper$3 refreshHelper$3) {
        this.f195301d = refreshHelper$3;
    }

    @Override // java.lang.Runnable
    public void run() {
        r3 r3Var = this.f195301d.f194492d.f194820e;
        if (r3Var != null) {
            r3Var.notifyDataSetChanged();
        }
    }
}
