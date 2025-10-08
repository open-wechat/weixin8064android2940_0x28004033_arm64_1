package uu3;

import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f375852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f375853e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ADInfo f375854f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(String str, AppCompatImageView appCompatImageView, ADInfo aDInfo, Continuation continuation) {
        super(2, continuation);
        this.f375852d = str;
        this.f375853e = appCompatImageView;
        this.f375854f = aDInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        j3 j3Var = new j3(this.f375852d, this.f375853e, this.f375854f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        return j3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        j3 j3Var = (j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j3Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        nr3.s3.c(this.f375852d, this.f375853e, this.f375854f);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createEasyBuyView$2");
        return f0Var;
    }
}
