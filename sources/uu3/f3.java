package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class f3 {

    /* renamed from: a, reason: collision with root package name */
    public final View f375790a;

    /* renamed from: b, reason: collision with root package name */
    public final float f375791b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f375792c;

    public f3(View view, float f16, JSONObject obj) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(obj, "obj");
        this.f375790a = view;
        this.f375791b = f16;
        this.f375792c = obj;
    }

    public final JSONObject a() {
        SnsMethodCalculate.markStartTimeMs("getObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$OutlineInfo");
        SnsMethodCalculate.markEndTimeMs("getObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$OutlineInfo");
        return this.f375792c;
    }
}
