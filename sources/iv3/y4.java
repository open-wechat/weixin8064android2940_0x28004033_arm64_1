package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f273117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c6 f273118e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(c6 c6Var, Continuation continuation) {
        super(2, continuation);
        this.f273118e = c6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        y4 y4Var = new y4(this.f273118e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        return y4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        Object objInvokeSuspend = ((y4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f273117d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zC = oj.C();
            String str = null;
            c6 c6Var = this.f273118e;
            if (zC) {
                zx3.c cVarZ = c6.z(c6Var);
                if (cVarZ != null) {
                    str = cVarZ.likedIconDark;
                }
            } else {
                zx3.c cVarZ2 = c6.z(c6Var);
                if (cVarZ2 != null) {
                    str = cVarZ2.likedIcon;
                }
            }
            if (str == null) {
                str = "";
            }
            qu3.r rVar = qu3.r.f340370a;
            WeImageView weImageViewA = c6.A(c6Var);
            this.f273117d = 1;
            if (rVar.e(str, weImageViewA, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$initLikedIcon$1");
        return f0Var;
    }
}
