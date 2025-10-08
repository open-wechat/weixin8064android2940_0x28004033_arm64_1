package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.yf;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class d0 implements yf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f158974a;

    public d0(ImproveInputUIC improveInputUIC) {
        this.f158974a = improveInputUIC;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yf
    public final void a(ny3.a aVar) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$showInputView$2");
        kotlin.jvm.internal.o.d(aVar);
        ImproveInputUIC.C3(this.f158974a, aVar);
        SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$showInputView$2");
    }
}
