package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FTSAddWw f129850d;

    public t(FTSAddWw fTSAddWw) {
        this.f129850d = fTSAddWw;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSAddWw fTSAddWw = this.f129850d;
        fTSAddWw.f129595i.getFtsEditText().m();
        fTSAddWw.f129595i.getFtsEditText().s();
    }
}
