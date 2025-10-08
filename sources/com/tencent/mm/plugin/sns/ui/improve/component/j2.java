package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.yf;

/* loaded from: classes4.dex */
public final class j2 implements yf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldInputUIC f159039a;

    public j2(SnsWsFoldInputUIC snsWsFoldInputUIC) {
        this.f159039a = snsWsFoldInputUIC;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yf
    public final void a(ny3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$showInputView$2");
        kotlin.jvm.internal.o.d(aVar);
        SnsWsFoldInputUIC.D3(this.f159039a, aVar);
        SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$showInputView$2");
    }
}
