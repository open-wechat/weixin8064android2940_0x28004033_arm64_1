package com.tencent.mm.plugin.aa.ui;

/* loaded from: classes10.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AARemittanceUI f68475d;

    public h0(AARemittanceUI aARemittanceUI) {
        this.f68475d = aARemittanceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AARemittanceUI aARemittanceUI = this.f68475d;
        aARemittanceUI.f68274h = aARemittanceUI.f68280q.getWidth();
        aARemittanceUI.f68282s.setVisibility(8);
        int i16 = aARemittanceUI.f68274h;
    }
}
