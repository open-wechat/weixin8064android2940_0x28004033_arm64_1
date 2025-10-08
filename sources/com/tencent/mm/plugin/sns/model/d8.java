package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d8 implements y3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x7 f154377a;

    public d8(x7 x7Var) {
        this.f154377a = x7Var;
    }

    public void a(boolean z16, z3 z3Var) {
        SnsMethodCalculate.markStartTimeMs("onSightUpLoadEnd", "com.tencent.mm.plugin.sns.model.UploadManager$6");
        if (!z16) {
            this.f154377a.d();
        }
        SnsMethodCalculate.markEndTimeMs("onSightUpLoadEnd", "com.tencent.mm.plugin.sns.model.UploadManager$6");
    }
}
