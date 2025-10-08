package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final /* synthetic */ class a8$$a implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a8 f154269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f154270b;

    public /* synthetic */ a8$$a(a8 a8Var, SnsInfo snsInfo) {
        this.f154269a = a8Var;
        this.f154270b = snsInfo;
    }

    public final void a(boolean z16) {
        a8 a8Var = this.f154269a;
        a8Var.getClass();
        SnsMethodCalculate.markStartTimeMs("lambda$run$0", "com.tencent.mm.plugin.sns.model.UploadManager$3");
        if (z16) {
            a8Var.f154268d.l(this.f154270b, -1, 7, "sns BackVideo is remux error");
        }
        SnsMethodCalculate.markEndTimeMs("lambda$run$0", "com.tencent.mm.plugin.sns.model.UploadManager$3");
    }
}
