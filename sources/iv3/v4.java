package iv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f273061e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c6 f273062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(SnsInfo snsInfo, c6 c6Var, Continuation continuation) {
        super(2, continuation);
        this.f273061e = snsInfo;
        this.f273062f = c6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        v4 v4Var = new v4(this.f273061e, this.f273062f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        return v4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        Object objInvokeSuspend = ((v4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273060d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            nr3.z2 z2Var = nr3.z2.f313937a;
            SnsInfo snsInfo = this.f273061e;
            kotlinx.coroutines.flow.j jVarC = z2Var.c(snsInfo.getSnsId());
            u4 u4Var = new u4(this.f273062f, snsInfo);
            this.f273060d = 1;
            if (((al5.g) jVarC).a(u4Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$handleInteractType$1$1");
        return f0Var;
    }
}
