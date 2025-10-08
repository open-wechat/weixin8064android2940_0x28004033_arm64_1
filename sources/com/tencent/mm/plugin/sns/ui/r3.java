package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p3 f160429d;

    public r3(p3 p3Var) {
        this.f160429d = p3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$1");
        this.f160429d.f();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.GalleryFooterNew$1");
    }
}
