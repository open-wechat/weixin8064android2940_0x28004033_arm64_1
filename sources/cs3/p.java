package cs3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.p f205810d;

    /* renamed from: e */
    public final /* synthetic */ q f205811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(di5.p pVar, q qVar) {
        super(2);
        this.f205810d = pVar;
        this.f205811e = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$request$1");
        int iIntValue = ((Number) obj).intValue();
        String respUsername = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$request$1");
        kotlin.jvm.internal.o.g(respUsername, "respUsername");
        di5.p pVar = this.f205810d;
        if (iIntValue != 0 || TextUtils.isEmpty(respUsername)) {
            pVar.invoke(Integer.valueOf(iIntValue), respUsername);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$request$1");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$updateContact", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
            this.f205811e.getClass();
            SnsMethodCalculate.markStartTimeMs("updateContact", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
            try {
                AdLandingPagesProxy.getInstance().updateContact(respUsername);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.FollowBrand", "there is an exception: " + th6.getMessage(), null);
            }
            SnsMethodCalculate.markEndTimeMs("updateContact", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
            SnsMethodCalculate.markEndTimeMs("access$updateContact", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser");
            pVar.invoke(0, respUsername);
            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$request$1");
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$request$1");
        return f0Var;
    }
}
