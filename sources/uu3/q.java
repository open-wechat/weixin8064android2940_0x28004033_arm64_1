package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375982d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(d3 d3Var) {
        super(1);
        this.f375982d = d3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$measureAbsolute$1$1");
        JSONObject o16 = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$measureAbsolute$1$1");
        kotlin.jvm.internal.o.g(o16, "o");
        d3 d3Var = this.f375982d;
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getAbsoluteChildren", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        List list = (List) ((LinkedHashMap) d3Var.f375747s).get(o16);
        SnsMethodCalculate.markEndTimeMs("getAbsoluteChildren", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$measureAbsolute$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$measureAbsolute$1$1");
        return list;
    }
}
