package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.jv5;

/* loaded from: classes4.dex */
public final class o1 implements h3 {

    /* renamed from: d */
    public final /* synthetic */ jv5 f161371d;

    public o1(jv5 jv5Var) {
        this.f161371d = jv5Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentEmojiInfoCache", "batchCommentContentFromServer errType:" + i16 + " errCode:" + i17 + " reqSize:" + this.f161371d.f402708e.size(), null);
        if (i16 == 0 && i17 == 0) {
            ((rd5.t0) rd5.t0.f344539d).B(new l1(oVar, this.f161371d));
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new m1(this.f161371d));
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        n1 n1Var2 = n1.f161364d;
        SnsMethodCalculate.markStartTimeMs("access$getReqCgiTimeIntervalSeconds$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        SnsMethodCalculate.markEndTimeMs("access$getReqCgiTimeIntervalSeconds$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        long j16 = (long) ((u1.f161415g * 1000) + 100);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(n1Var2, j16, false);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache$batchCommentContentFromServer$1");
        return 0;
    }
}
