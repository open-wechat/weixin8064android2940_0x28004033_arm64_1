package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class h3 {

    /* renamed from: a, reason: collision with root package name */
    public final View f375810a;

    /* renamed from: b, reason: collision with root package name */
    public final e3 f375811b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f375812c;

    /* renamed from: d, reason: collision with root package name */
    public String f375813d;

    /* renamed from: e, reason: collision with root package name */
    public String f375814e;

    public h3(View view, e3 layoutParamsInfo, JSONObject jSONObject, String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        jSONObject = (i16 & 4) != 0 ? null : jSONObject;
        str = (i16 & 8) != 0 ? null : str;
        str2 = (i16 & 16) != 0 ? null : str2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(layoutParamsInfo, "layoutParamsInfo");
        this.f375810a = view;
        this.f375811b = layoutParamsInfo;
        this.f375812c = jSONObject;
        this.f375813d = str;
        this.f375814e = str2;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        String str = this.f375813d;
        SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        return str;
    }

    public final e3 b() {
        SnsMethodCalculate.markStartTimeMs("getLayoutParamsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        SnsMethodCalculate.markEndTimeMs("getLayoutParamsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        return this.f375811b;
    }

    public final View c() {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        return this.f375810a;
    }

    public final void d(String str) {
        SnsMethodCalculate.markStartTimeMs("setId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        this.f375813d = str;
        SnsMethodCalculate.markEndTimeMs("setId", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
    }

    public final void e(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("setObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        this.f375812c = jSONObject;
        SnsMethodCalculate.markEndTimeMs("setObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
    }

    public final void f(String str) {
        SnsMethodCalculate.markStartTimeMs("setViewType", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
        this.f375814e = str;
        SnsMethodCalculate.markEndTimeMs("setViewType", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$ViewNode");
    }
}
