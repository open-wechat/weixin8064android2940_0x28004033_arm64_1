package uu3;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f375900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f375901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o0 o0Var, FrameLayout frameLayout) {
        super(0);
        this.f375900d = o0Var;
        this.f375901e = frameLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$9");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$9");
        FrameLayout dynamicViewContainer = this.f375901e;
        kotlin.jvm.internal.o.f(dynamicViewContainer, "$dynamicViewContainer");
        SnsMethodCalculate.markStartTimeMs("access$measureAbsolute", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        o0 o0Var = this.f375900d;
        o0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("measureAbsolute", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        d3 d3Var = o0Var.f375954y;
        if (d3Var != null) {
            SnsMethodCalculate.markStartTimeMs("setAttachedAbsoluteView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            SnsMethodCalculate.markEndTimeMs("setAttachedAbsoluteView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            SnsMethodCalculate.markStartTimeMs("getRootObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            JSONObject jSONObject = d3Var.f375743o;
            SnsMethodCalculate.markEndTimeMs("getRootObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            if (jSONObject != null) {
                s3.f376019a.A(jSONObject, new q(d3Var), new t(jSONObject, d3Var, o0Var, dynamicViewContainer));
            }
        }
        SnsMethodCalculate.markEndTimeMs("measureAbsolute", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("access$measureAbsolute", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$9");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$9");
        return f0Var;
    }
}
