package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m6 implements n9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i6 f159902a;

    public m6(i6 i6Var) {
        this.f159902a = i6Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void c(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.NewSightWidget$1");
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.NewSightWidget$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void d(int i16, sr4.a aVar, String str) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.NewSightWidget$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "handleBackgroundVideo >> workType: %d, workTagId: %s", Integer.valueOf(i16), str);
        i6 i6Var = this.f159902a;
        if (!TextUtils.equals(str, i6.o(i6Var)) || TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "handleBackgroundVideo >> workTagId is error, backgroundRemuxWorkId: %s, workTagId: %s", i6.o(i6Var), str);
        } else {
            if (i16 != 1 || aVar == null) {
                i6.q(i6Var);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "current video failed", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "result is success, go to replace video", null);
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
                i6Var.v();
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            }
            com.tencent.mm.plugin.sns.statistics.p0.f155223a.d(false);
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.NewSightWidget$1");
    }
}
