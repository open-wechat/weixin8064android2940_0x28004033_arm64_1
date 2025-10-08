package nr3;

import android.widget.CheckBox;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313846e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 f313847f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ js3.w f313848g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(CheckBox checkBox, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var, js3.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f313846e = checkBox;
        this.f313847f = i2Var;
        this.f313848g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        t tVar = new t(this.f313846e, this.f313847f, this.f313848g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        Object objInvokeSuspend = ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l lVar;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313845d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            CheckBox checkBox = this.f313846e;
            if (checkBox != null && checkBox.isChecked()) {
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var = this.f313847f;
                i2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                SnsMethodCalculate.markEndTimeMs("getFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                if (!i2Var.f153120a) {
                    o5 o5Var = o5.f313790a;
                    String strA = this.f313848g.b().a();
                    this.f313845d = 1;
                    obj = o5Var.b(strA, 1000, this);
                    if (obj == aVar) {
                        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
                        return aVar;
                    }
                }
            }
            lVar = new l(false, true);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
            return lVar;
        }
        if (i16 != 1) {
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
            throw illegalStateException;
        }
        ResultKt.throwOnFailure(obj);
        lVar = new l(true, ((Boolean) obj).booleanValue());
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$finderReqDeferred$1");
        return lVar;
    }
}
