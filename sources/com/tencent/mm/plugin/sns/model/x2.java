package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import wq4.uu5;

/* loaded from: classes4.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f155003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uu5 f155004e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f155005f;

    public x2(c3 c3Var, boolean z16, uu5 uu5Var, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f155003d = z16;
        this.f155004e = uu5Var;
        this.f155005f = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$2");
        if (this.f155003d) {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            List<nt0.h8> list = c3.f154326h;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            for (nt0.h8 h8Var : list) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "notify list ", null);
                h8Var.T5(this.f155004e);
            }
        }
        this.f155005f.sendEmptyMessage(0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$2");
    }
}
