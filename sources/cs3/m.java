package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ q f205798d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar) {
        super(2);
        this.f205798d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$doAction$1");
        int iIntValue = ((Number) obj).intValue();
        String rspUsername = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$doAction$1");
        kotlin.jvm.internal.o.g(rspUsername, "rspUsername");
        SnsMethodCalculate.markStartTimeMs("access$toJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        this.f205798d.q(iIntValue, rspUsername);
        SnsMethodCalculate.markEndTimeMs("access$toJS", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$doAction$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$doAction$1");
        return f0Var;
    }
}
