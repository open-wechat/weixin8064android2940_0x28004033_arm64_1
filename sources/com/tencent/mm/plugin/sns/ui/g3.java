package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h3 f158604d;

    public g3(h3 h3Var) {
        this.f158604d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.GalleryFooter$1$1");
        this.f158604d.f158678d.f();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.GalleryFooter$1$1");
    }
}
