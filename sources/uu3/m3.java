package uu3;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f375908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f375909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f375910g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f375911h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h3 f375912i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(d3 d3Var, JSONObject jSONObject, boolean z16, Context context, boolean z17, h3 h3Var) {
        super(1);
        this.f375907d = d3Var;
        this.f375908e = jSONObject;
        this.f375909f = z16;
        this.f375910g = context;
        this.f375911h = z17;
        this.f375912i = h3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createFlexViewInternal$1");
        JSONObject it = (JSONObject) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createFlexViewInternal$1");
        kotlin.jvm.internal.o.g(it, "it");
        d3 d3Var = this.f375907d;
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getObj2ParentMap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        Map map = d3Var.f375745q;
        SnsMethodCalculate.markEndTimeMs("getObj2ParentMap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        JSONObject jSONObject = this.f375908e;
        map.put(it, jSONObject);
        d3Var.k(jSONObject);
        d3Var.k(it);
        boolean z16 = this.f375909f || kotlin.jvm.internal.o.b(it.optString(gl.d4.COL_ID), "mainElementContainer");
        s3 s3Var = s3.f376019a;
        SnsMethodCalculate.markStartTimeMs("access$createFlexViewInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        h3 h3VarF = s3Var.f(d3Var, it, this.f375910g, z16);
        SnsMethodCalculate.markEndTimeMs("access$createFlexViewInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        if (h3VarF != null) {
            if (this.f375911h && !z16) {
                SnsMethodCalculate.markStartTimeMs("getOtherAlphaAnimViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                List list = d3Var.f375749u;
                SnsMethodCalculate.markEndTimeMs("getOtherAlphaAnimViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                ((ArrayList) list).add(h3VarF.c());
            }
            if (!kotlin.jvm.internal.o.b(it.optString("position"), "absolute")) {
                h3 h3Var = this.f375912i;
                View viewC = h3Var.c();
                ViewGroup viewGroup = viewC instanceof ViewGroup ? (ViewGroup) viewC : null;
                if (viewGroup == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Factory", "parentView is null!  " + h3Var.b(), null);
                }
                e3 e3VarB = h3VarF.b();
                e3VarB.getClass();
                SnsMethodCalculate.markStartTimeMs("toFlexBoxLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
                FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(e3VarB.f375773k, e3VarB.f375774l);
                layoutParams.f25818d = e3VarB.f375775m;
                layoutParams.f25819e = e3VarB.f375776n;
                layoutParams.f25820f = e3VarB.f375777o;
                layoutParams.f25821g = -1;
                layoutParams.f25822h = e3VarB.f375778p;
                layoutParams.f25824m = e3VarB.f375780r;
                layoutParams.f25823i = e3VarB.f375779q;
                layoutParams.f25826o = e3VarB.f375782t;
                layoutParams.f25825n = e3VarB.f375781s;
                layoutParams.f25827p = false;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = e3VarB.f375766d;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = e3VarB.f375765c;
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = e3VarB.f375764b;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = e3VarB.f375763a;
                SnsMethodCalculate.markEndTimeMs("toFlexBoxLayoutParams", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$LayoutParamsInfo");
                if (viewGroup != null) {
                    viewGroup.addView(h3VarF.c(), layoutParams);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createFlexViewInternal$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$createFlexViewInternal$1");
        return f0Var;
    }
}
