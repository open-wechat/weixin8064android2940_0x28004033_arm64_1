package com.tencent.mm.plugin.sns.model;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f4 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f154404d;

    public f4(g4 g4Var) {
        this.f154404d = g4Var;
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
        g4 g4Var = this.f154404d;
        if (g4.e(g4Var) != null && g4.f(g4Var).equals(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new e4(this, str, i16));
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
        g4 g4Var = this.f154404d;
        if (g4.e(g4Var) != null && g4.f(g4Var).equals(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new d4(this, str, j16, j17));
        }
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onDataAvailable", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
        g4 g4Var = this.f154404d;
        if (g4.e(g4Var) != null && g4.f(g4Var).equals(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new c4(this, str, j16, j17));
        }
        SnsMethodCalculate.markEndTimeMs("onDataAvailable", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onM3U8Ready", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
        SnsMethodCalculate.markEndTimeMs("onM3U8Ready", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        SnsMethodCalculate.markStartTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
        g4 g4Var = this.f154404d;
        if (g4.e(g4Var) != null && g4.f(g4Var).equals(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new b4(this, str, j16, j17, videoInfo));
        }
        SnsMethodCalculate.markEndTimeMs("onMoovReady", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1");
    }
}
