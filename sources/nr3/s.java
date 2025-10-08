package nr3;

import android.widget.CheckBox;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckBox f313832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 f313833f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ js3.w f313834g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(CheckBox checkBox, com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var, js3.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f313832e = checkBox;
        this.f313833f = i2Var;
        this.f313834g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        s sVar = new s(this.f313832e, this.f313833f, this.f313834g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        Object objInvokeSuspend = ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l lVar;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313831d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            CheckBox checkBox = this.f313832e;
            if (checkBox != null && checkBox.isChecked()) {
                com.tencent.mm.plugin.sns.ad.landingpage.component.comp.i2 i2Var = this.f313833f;
                i2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getBrandStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                SnsMethodCalculate.markEndTimeMs("getBrandStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$FollowStatus");
                if (!i2Var.f153121b) {
                    o5 o5Var = o5.f313790a;
                    String strA = this.f313834g.a().a();
                    this.f313831d = 1;
                    obj = o5Var.a(strA, 182, this);
                    if (obj == aVar) {
                        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
                        return aVar;
                    }
                }
            }
            lVar = new l(false, true);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
            return lVar;
        }
        if (i16 != 1) {
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
            throw illegalStateException;
        }
        ResultKt.throwOnFailure(obj);
        lVar = new l(true, ((Boolean) obj).booleanValue());
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdCombineFollowHfScreenHelper$showHfScreen$7$1$brandReqDeferred$1");
        return lVar;
    }
}
