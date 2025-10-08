package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f376006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f376007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(di5.l lVar, di5.l lVar2) {
        super(1);
        this.f376006d = lVar;
        this.f376007e = lVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$traverseObjByJSONArray$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$traverseObjByJSONArray$2");
        if (obj instanceof JSONObject) {
            s3.f376019a.B((JSONObject) obj, this.f376006d, this.f376007e);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$traverseObjByJSONArray$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$traverseObjByJSONArray$2");
        return f0Var;
    }
}
