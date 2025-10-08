package com.tencent.mm.plugin.account.ui;

/* loaded from: classes13.dex */
public class eg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ fg f69510d;

    public eg(fg fgVar) {
        this.f69510d = fgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        fg fgVar = this.f69510d;
        fgVar.f69540e.f69322f.clearFocus();
        fgVar.f69540e.f69322f.requestFocus();
    }
}
