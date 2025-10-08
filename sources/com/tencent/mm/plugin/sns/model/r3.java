package com.tencent.mm.plugin.sns.model;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3 f154885a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(t3 t3Var, Looper looper) {
        super(looper);
        this.f154885a = t3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        t3 t3Var = this.f154885a;
        int i16 = t3Var.f154929c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        if (i16 < 5) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            long j16 = t3Var.f154928b;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
            if (jCurrentTimeMillis - j16 <= 300000) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                boolean z16 = t3Var.f154927a;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                if (z16) {
                    SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$1");
                    return;
                }
                if (t3.f154925e) {
                    new s3(t3Var).f("");
                }
                SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$1");
                return;
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        t3.f154925e = false;
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.model.RemoveSnsTask$1");
    }
}
