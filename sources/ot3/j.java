package ot3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f322344d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.l lVar) {
        super(1);
        this.f322344d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$2");
        b r16 = (b) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$2");
        kotlin.jvm.internal.o.g(r16, "r");
        this.f322344d.invoke(r16);
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        m2.j("IPCCgiRequestHelper", "callback no weak ref is invoke!", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper$requestCgi$2");
        return f0Var;
    }
}
