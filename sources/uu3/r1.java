package uu3;

import android.graphics.PorterDuff;
import androidx.appcompat.widget.AppCompatImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f376001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f376002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ADXml f376003f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f376004g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(m2 m2Var, ADXml aDXml, d3 d3Var, Continuation continuation) {
        super(2, continuation);
        this.f376002e = m2Var;
        this.f376003f = aDXml;
        this.f376004g = d3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        r1 r1Var = new r1(this.f376002e, this.f376003f, this.f376004g, continuation);
        r1Var.f376001d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        return r1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        r1 r1Var = (r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r1Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f376001d;
        SnsMethodCalculate.markStartTimeMs("access$observeActionLinkUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        m2 m2Var = this.f376002e;
        m2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("observeActionLinkUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        ADXml aDXml = this.f376003f;
        if (aDXml != null && (adClickActionInfo = aDXml.adActionLinkClickInfo) != null && aDXml.adCheckDownloadAppInfo != null) {
            if (adClickActionInfo.a()) {
                d3 d3Var = this.f376004g;
                AppCompatImageView appCompatImageViewB = d3Var.b();
                if (appCompatImageViewB != null) {
                    appCompatImageViewB.setColorFilter(appCompatImageViewB.getContext().getResources().getColor(R.color.f35365a5), PorterDuff.Mode.SRC_IN);
                }
                if (d3Var.c() != null) {
                    AdClickActionInfo adClickActionInfo2 = aDXml.adActionLinkClickInfo;
                    String str = adClickActionInfo2.A;
                    String str2 = adClickActionInfo2.B;
                    kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new m1(str, str2, null), 2, null);
                    kotlinx.coroutines.l.d(x0Var, null, null, new o1(str, d3Var, m2Var, str2, null), 3, null);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("observeActionLinkUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        SnsMethodCalculate.markEndTimeMs("access$observeActionLinkUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$2$2");
        return f0Var;
    }
}
