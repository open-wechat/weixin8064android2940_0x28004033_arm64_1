package uu3;

import android.content.res.ColorStateList;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f375684a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f375685b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f375686c;

    /* renamed from: d, reason: collision with root package name */
    public final d3 f375687d;

    /* renamed from: e, reason: collision with root package name */
    public final List f375688e;

    public a1(View view, JSONObject animObj, JSONObject viewInfoObj, d3 dynamicViewContext) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(animObj, "animObj");
        kotlin.jvm.internal.o.g(viewInfoObj, "viewInfoObj");
        kotlin.jvm.internal.o.g(dynamicViewContext, "dynamicViewContext");
        this.f375684a = view;
        this.f375685b = animObj;
        this.f375686c = viewInfoObj;
        this.f375687d = dynamicViewContext;
        this.f375688e = new ArrayList();
    }

    public final JSONObject a() {
        SnsMethodCalculate.markStartTimeMs("getAnimObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        SnsMethodCalculate.markEndTimeMs("getAnimObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        return this.f375685b;
    }

    public final List b() {
        SnsMethodCalculate.markStartTimeMs("getCurrentAttachedAnims", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        List list = this.f375688e;
        SnsMethodCalculate.markEndTimeMs("getCurrentAttachedAnims", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        return list;
    }

    public final View c() {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        return this.f375684a;
    }

    public final JSONObject d() {
        SnsMethodCalculate.markStartTimeMs("getViewInfoObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        SnsMethodCalculate.markEndTimeMs("getViewInfoObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        return this.f375686c;
    }

    public final void e() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.AnimationInfo", "reset", null);
        View view = this.f375684a;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        JSONObject jSONObject = this.f375686c;
        boolean zHas = jSONObject.has("translate-x");
        d3 d3Var = this.f375687d;
        if (zHas) {
            view.setTranslationX(s3.f376019a.q(jSONObject, "translate-x", 0.0f, d3Var));
        } else {
            view.setTranslationX(0.0f);
        }
        if (jSONObject.has("translate-y")) {
            view.setTranslationY(s3.f376019a.q(jSONObject, "translate-y", 0.0f, d3Var));
        } else {
            view.setTranslationY(0.0f);
        }
        if (jSONObject.has("alpha")) {
            View view2 = this.f375684a;
            float fOptDouble = (float) jSONObject.optDouble("alpha");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(fOptDouble));
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AnimationInfo", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AnimationInfo", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            View view3 = this.f375684a;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AnimationInfo", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AnimationInfo", "reset", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (view instanceof TextView) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            if (jSONObject.has("background-color")) {
                p4.f375976a.m(jSONObject, stateListDrawable);
            }
            int iY = s3.f376019a.y(jSONObject, -1);
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[0]}, new int[]{iY});
            if (jSONObject.has("color")) {
                colorStateList = p4.f375976a.r(jSONObject, iY);
            }
            ((TextView) view).setTextColor(colorStateList);
            ((TextView) view).setBackground(stateListDrawable);
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
    }
}
