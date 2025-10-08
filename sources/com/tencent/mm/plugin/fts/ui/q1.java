package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FTSChattingConvUI f129837d;

    public q1(FTSChattingConvUI fTSChattingConvUI) {
        this.f129837d = fTSChattingConvUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSChattingConvUI fTSChattingConvUI = this.f129837d;
        fTSChattingConvUI.f129595i.getFtsEditText().m();
        fTSChattingConvUI.f129595i.getFtsEditText().s();
    }
}
