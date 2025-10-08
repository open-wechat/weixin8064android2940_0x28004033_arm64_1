package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f375975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(int i16) {
        super(1);
        this.f375975d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$processGridElementContainer$1$1");
        JSONObject it = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$processGridElementContainer$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        it.put("grid-item-index", String.valueOf(this.f375975d));
        Boolean boolValueOf = Boolean.valueOf(it.optJSONArray("children") == null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$processGridElementContainer$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$processGridElementContainer$1$1");
        return boolValueOf;
    }
}
