package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n6 implements n9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i6 f160016a;

    public n6(i6 i6Var) {
        this.f160016a = i6Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void c(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.NewSightWidget$2");
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.NewSightWidget$2");
    }

    @Override // com.tencent.mm.plugin.sns.ui.n9
    public void d(int i16, sr4.a aVar, String str) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.NewSightWidget$2");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "handleBackgroundVideo getRemuxVideoWork >> workType: %d, workTagId: %s", Integer.valueOf(i16), str);
        i6 i6Var = this.f160016a;
        if (!TextUtils.equals(str, i6.o(i6Var)) || TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "handleBackgroundVideo getRemuxVideoWork >> workTagId is error, backgroundRemuxWorkId: %s, workTagId: %s", i6.o(i6Var), str);
        } else if (aVar == null) {
            i6.q(i6Var);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightWidget", "handleBackgroundVideo getRemuxVideoWork >> isError: %s", str);
        } else if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "handleBackgroundVideo getRemuxVideoWork >> isSuccess workTagId: %s", str);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            i6Var.v();
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
        } else if (i16 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "handleBackgroundVideo getRemuxVideoWork >> isFailed workTagId: %s", str);
            i6.q(i6Var);
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightWidget", "work is running", null);
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            boolean z16 = i6Var.P;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.NewSightWidget");
            if (z16) {
                ((js0.g8) ((zj0.o0) bv4.n0.c(zj0.o0.class))).ga(i6.o(i6Var), 9);
            } else {
                ((oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class))).ga(i6.o(i6Var), 9);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.NewSightWidget$2");
    }
}
