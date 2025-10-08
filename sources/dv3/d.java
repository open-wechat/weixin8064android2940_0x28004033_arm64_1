package dv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import nr3.h0;
import nr3.n1;
import nr3.z2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f216497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f216498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f216499f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(SnsInfo snsInfo, t tVar, Continuation continuation) {
        super(2, continuation);
        this.f216498e = snsInfo;
        this.f216499f = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        d dVar = new d(this.f216498e, this.f216499f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f216497d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z2 z2Var = z2.f313937a;
            SnsInfo snsInfo = this.f216498e;
            String snsId = snsInfo.getSnsId();
            SnsMethodCalculate.markStartTimeMs("getAdBreakFramePAGPlayEndFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            SnsMethodCalculate.markStartTimeMs("getBreakFramePAGPlayEndFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            h2 h2Var = z2.f313947k;
            SnsMethodCalculate.markEndTimeMs("getBreakFramePAGPlayEndFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            SnsMethodCalculate.markEndTimeMs("getAdBreakFramePAGPlayEndFlow", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper");
            c cVar = new c(this.f216499f, snsInfo);
            this.f216497d = 1;
            SnsMethodCalculate.markStartTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdBreakFramePAGPlayEndFlow$$inlined$map$1");
            h0 h0Var = new h0(cVar);
            SnsMethodCalculate.markStartTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getBreakFramePAGPlayEndFlow$$inlined$filter$1");
            Object objA = h2Var.a(new n1(h0Var, snsId), this);
            if (objA == uh5.a.f373049d) {
                SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getBreakFramePAGPlayEndFlow$$inlined$filter$1");
            } else {
                SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getBreakFramePAGPlayEndFlow$$inlined$filter$1");
                objA = f0Var;
            }
            if (objA == uh5.a.f373049d) {
                SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdBreakFramePAGPlayEndFlow$$inlined$map$1");
            } else {
                SnsMethodCalculate.markEndTimeMs("collect", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdBreakFramePAGPlayEndFlow$$inlined$map$1");
                objA = f0Var;
            }
            if (objA == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1");
        return f0Var;
    }
}
