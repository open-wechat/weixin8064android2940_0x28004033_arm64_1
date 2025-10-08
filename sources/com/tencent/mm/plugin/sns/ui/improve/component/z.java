package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.yf;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class z implements yf {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f159159a;

    public z(ImproveInputUIC improveInputUIC) {
        this.f159159a = improveInputUIC;
    }

    @Override // com.tencent.mm.plugin.sns.ui.yf
    public final void a(ny3.a aVar) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replayComment$2");
        kotlin.jvm.internal.o.d(aVar);
        ImproveInputUIC.C3(this.f159159a, aVar);
        SnsMethodCalculate.markEndTimeMs("onCommentSend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$replayComment$2");
    }
}
