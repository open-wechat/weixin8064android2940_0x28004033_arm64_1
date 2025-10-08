package uu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f375973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(SnsInfo snsInfo, m2 m2Var) {
        super(0);
        this.f375972d = snsInfo;
        this.f375973e = m2Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVarP;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$1");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f375972d) && (vVarP = this.f375973e.P()) != null) {
            vVarP.b();
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$onBindDynamicComponent$1");
        return f0Var;
    }
}
