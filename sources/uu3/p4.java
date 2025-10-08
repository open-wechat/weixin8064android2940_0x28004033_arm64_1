package uu3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p4 {

    /* renamed from: a */
    public static final p4 f375976a = new p4();

    /* renamed from: b */
    public static final oh5.g f375977b = oh5.h.a(f4.f375793d);

    /* renamed from: c */
    public static final oh5.g f375978c;

    /* renamed from: d */
    public static final oh5.g f375979d;

    /* renamed from: e */
    public static final oh5.g f375980e;

    /* renamed from: f */
    public static final oh5.g f375981f;

    static {
        oh5.h.a(a4.f375697d);
        f375978c = oh5.h.a(b4.f375702d);
        f375979d = oh5.h.a(d4.f375755d);
        f375980e = oh5.h.a(c4.f375715d);
        f375981f = oh5.h.a(e4.f375783d);
    }

    public final Drawable a(SnsInfo snsInfo, Context context, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getCardBottomLogoIconResource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Drawable drawable = null;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getCardBottomLogoIconResource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return null;
        }
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getCardBottomLogoIconResource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return null;
        }
        int iQ = pw3.l0.q(snsInfo, i16, i17);
        if (oj.C()) {
            if (iQ == 1) {
                drawable = context.getDrawable(R.raw.album_ad_link_tag_weapp_dark);
            } else if (iQ == 2) {
                drawable = context.getDrawable(R.raw.sns_ad_mini_shop_dark_icon);
            } else if (iQ == 3) {
                drawable = context.getDrawable(R.raw.album_ad_finder_link_dark_icon);
            }
        } else if (iQ == 1) {
            drawable = context.getDrawable(R.raw.album_ad_link_tag_weapp);
        } else if (iQ == 2) {
            drawable = context.getDrawable(R.raw.sns_ad_mini_shop_icon);
        } else if (iQ == 3) {
            drawable = context.getDrawable(R.raw.album_ad_finder_link_icon);
        }
        SnsMethodCalculate.markEndTimeMs("getCardBottomLogoIconResource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return drawable;
    }

    public final String b(SnsInfo snsInfo, Context context, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        String string = null;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return null;
        }
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return null;
        }
        ADInfo adInfo = snsInfo.getAdInfo();
        int iQ = pw3.l0.q(snsInfo, i16, i17);
        if ((adInfo != null && adInfo.isWeapp() && !snsInfo.isTurnCardAd()) || iQ == 1) {
            string = context.getString(R.string.j6j);
        } else if (iQ == 2) {
            string = context.getString(R.string.m6o);
        } else if (iQ == 3) {
            string = context.getString(R.string.clc);
        }
        SnsMethodCalculate.markEndTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return string;
    }

    public final boolean c(View view) {
        SnsMethodCalculate.markStartTimeMs("getColorEnable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.d5g);
        boolean zBooleanValue = tag instanceof Boolean ? ((Boolean) tag).booleanValue() : true;
        SnsMethodCalculate.markEndTimeMs("getColorEnable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return zBooleanValue;
    }

    public final Interpolator d() {
        SnsMethodCalculate.markStartTimeMs("getEaseIn", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Interpolator interpolator = (Interpolator) ((oh5.n) f375978c).getValue();
        SnsMethodCalculate.markEndTimeMs("getEaseIn", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return interpolator;
    }

    public final Interpolator e() {
        SnsMethodCalculate.markStartTimeMs("getEaseInOut", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Interpolator interpolator = (Interpolator) ((oh5.n) f375980e).getValue();
        SnsMethodCalculate.markEndTimeMs("getEaseInOut", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return interpolator;
    }

    public final Interpolator f() {
        SnsMethodCalculate.markStartTimeMs("getEaseOut", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Interpolator interpolator = (Interpolator) ((oh5.n) f375979d).getValue();
        SnsMethodCalculate.markEndTimeMs("getEaseOut", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return interpolator;
    }

    public final JSONObject g(View view) {
        SnsMethodCalculate.markStartTimeMs("getInfoTag", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.d5h);
        JSONObject jSONObject = tag instanceof JSONObject ? (JSONObject) tag : null;
        SnsMethodCalculate.markEndTimeMs("getInfoTag", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return jSONObject;
    }

    public final Interpolator h() {
        SnsMethodCalculate.markStartTimeMs("getLinear", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        Interpolator interpolator = (Interpolator) ((oh5.n) f375977b).getValue();
        SnsMethodCalculate.markEndTimeMs("getLinear", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return interpolator;
    }

    public final oh5.l i(mt3.q qVar, CharSequence charSequence, ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("getRealValueByKey", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        String strR = wk5.i0.r(wk5.i0.t(aDXml.mKeyPrefix + '.' + ((Object) charSequence), "[", "", false, 4, null), "]", "", false);
        if (aDXml.mValuesMap.containsKey(strR)) {
            oh5.l lVar = new oh5.l(Boolean.TRUE, aDXml.mValuesMap.get(strR));
            SnsMethodCalculate.markEndTimeMs("getRealValueByKey", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return lVar;
        }
        if (!wk5.n0.f0(charSequence, "${", false, 2, null) || !wk5.n0.C(charSequence, "}", false, 2, null) || !kotlin.jvm.internal.o.b(charSequence.subSequence(2, charSequence.length() - 1), "TimelineObject.contentDesc")) {
            oh5.l lVar2 = new oh5.l(Boolean.FALSE, null);
            SnsMethodCalculate.markEndTimeMs("getRealValueByKey", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return lVar2;
        }
        String str = qVar.f306791c.ContentDesc;
        oh5.l lVar3 = new oh5.l(Boolean.valueOf(!wk5.n0.K(r4)), str != null ? str : "");
        SnsMethodCalculate.markEndTimeMs("getRealValueByKey", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return lVar3;
    }

    public final int j(Context context) {
        SnsMethodCalculate.markStartTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return 0;
        }
        Object systemService = context.getSystemService("window");
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager == null) {
            SnsMethodCalculate.markEndTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return 0;
        }
        int iMin = Math.min(windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight());
        SnsMethodCalculate.markEndTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return iMin;
    }

    public final boolean k(a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("isCustomRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        boolean z16 = a1Var.a().optBoolean("repeat") && a1Var.a().optInt("repeat-interval") != 0;
        SnsMethodCalculate.markEndTimeMs("isCustomRepeat", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return z16;
    }

    public final void l(Map alphaAnimation, a1 info) {
        SnsMethodCalculate.markStartTimeMs("processAlphaAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(alphaAnimation, "alphaAnimation");
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Utils", "processAlphaAnimation, animateId=" + info.a().optString("animationId") + " info.view=" + info.c() + ", info=" + info, null);
        JSONObject jSONObject = (JSONObject) alphaAnimation.get("alpha");
        double dOptDouble = jSONObject != null ? jSONObject.optDouble("from", 0.0d) : 0.0d;
        JSONObject jSONObject2 = (JSONObject) alphaAnimation.get("alpha");
        double dOptDouble2 = jSONObject2 != null ? jSONObject2.optDouble("to", 0.0d) : 0.0d;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        kotlin.jvm.internal.o.d(valueAnimatorOfFloat);
        u(valueAnimatorOfFloat, info);
        valueAnimatorOfFloat.addUpdateListener(new g4(dOptDouble, dOptDouble2, info.c()));
        if (k(info)) {
            o(valueAnimatorOfFloat, info);
        } else {
            ((ArrayList) info.b()).add(valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
        }
        SnsMethodCalculate.markEndTimeMs("processAlphaAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final void m(JSONObject obj, StateListDrawable bg6) {
        Context context;
        SnsMethodCalculate.markStartTimeMs("processBgColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(bg6, "bg");
        if (kotlin.jvm.internal.o.b(obj.optString("is-normal-style"), "true") && (context = com.tencent.mm.sdk.platformtools.a3.f181960a) != null) {
            bg6.addState(new int[]{android.R.attr.state_selected}, context.getDrawable(R.color.BW_0_Alpha_0_1));
        }
        s3 s3Var = s3.f376019a;
        int iU = s3Var.u(obj, 0);
        SnsMethodCalculate.markStartTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        ColorDrawable colorDrawable = new ColorDrawable(iU);
        SnsMethodCalculate.markEndTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("hover");
        if (jSONObjectOptJSONObject != null) {
            int iU2 = s3Var.u(jSONObjectOptJSONObject, iU);
            SnsMethodCalculate.markStartTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            ColorDrawable colorDrawable2 = new ColorDrawable(iU2);
            SnsMethodCalculate.markEndTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            bg6.addState(new int[]{android.R.attr.state_pressed}, colorDrawable2);
        }
        JSONObject jSONObjectOptJSONObject2 = obj.optJSONObject("disabled");
        if (jSONObjectOptJSONObject2 != null) {
            int iU3 = s3Var.u(jSONObjectOptJSONObject2, iU);
            SnsMethodCalculate.markStartTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            ColorDrawable colorDrawable3 = new ColorDrawable(iU3);
            SnsMethodCalculate.markEndTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            bg6.addState(new int[]{-16842910}, colorDrawable3);
        }
        bg6.addState(new int[0], colorDrawable);
        SnsMethodCalculate.markEndTimeMs("processBgColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final void n(Map colorAnims, a1 info) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        JSONObject jSONObjectOptJSONObject8;
        SnsMethodCalculate.markStartTimeMs("processColorAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(colorAnims, "colorAnims");
        kotlin.jvm.internal.o.g(info, "info");
        s3 s3Var = s3.f376019a;
        int iY = s3Var.y(info.d(), -1);
        JSONObject jSONObjectOptJSONObject9 = info.d().optJSONObject("hover");
        int iY2 = jSONObjectOptJSONObject9 != null ? s3Var.y(jSONObjectOptJSONObject9, iY) : iY;
        JSONObject jSONObjectOptJSONObject10 = info.d().optJSONObject("disabled");
        int iY3 = jSONObjectOptJSONObject10 != null ? s3Var.y(jSONObjectOptJSONObject10, iY) : iY;
        int iU = s3Var.u(info.d(), -1);
        JSONObject jSONObjectOptJSONObject11 = info.d().optJSONObject("hover");
        int iU2 = jSONObjectOptJSONObject11 != null ? s3Var.u(jSONObjectOptJSONObject11, iU) : iU;
        JSONObject jSONObjectOptJSONObject12 = info.d().optJSONObject("disabled");
        int iU3 = jSONObjectOptJSONObject12 != null ? s3Var.u(jSONObjectOptJSONObject12, iU) : iU;
        JSONObject jSONObject = (JSONObject) colorAnims.get("color");
        int iV = (jSONObject == null || (jSONObjectOptJSONObject8 = jSONObject.optJSONObject("from")) == null) ? iY : s3Var.v(jSONObjectOptJSONObject8, "color", iY);
        JSONObject jSONObject2 = (JSONObject) colorAnims.get("color");
        if (jSONObject2 != null && (jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("to")) != null) {
            iY = s3Var.v(jSONObjectOptJSONObject7, "color", iY);
        }
        int i16 = iY;
        JSONObject jSONObject3 = (JSONObject) colorAnims.get("hover-color");
        int iV2 = (jSONObject3 == null || (jSONObjectOptJSONObject6 = jSONObject3.optJSONObject("from")) == null) ? iY2 : s3Var.v(jSONObjectOptJSONObject6, "color", iY2);
        JSONObject jSONObject4 = (JSONObject) colorAnims.get("hover-color");
        int iV3 = (jSONObject4 == null || (jSONObjectOptJSONObject5 = jSONObject4.optJSONObject("to")) == null) ? iY2 : s3Var.v(jSONObjectOptJSONObject5, "color", iY2);
        JSONObject jSONObject5 = (JSONObject) colorAnims.get("background-color");
        int iV4 = (jSONObject5 == null || (jSONObjectOptJSONObject4 = jSONObject5.optJSONObject("from")) == null) ? iU : s3Var.v(jSONObjectOptJSONObject4, "color", iU);
        JSONObject jSONObject6 = (JSONObject) colorAnims.get("background-color");
        int iV5 = (jSONObject6 == null || (jSONObjectOptJSONObject3 = jSONObject6.optJSONObject("to")) == null) ? iU : s3Var.v(jSONObjectOptJSONObject3, "color", iU);
        JSONObject jSONObject7 = (JSONObject) colorAnims.get("hover-background-color");
        int iV6 = (jSONObject7 == null || (jSONObjectOptJSONObject2 = jSONObject7.optJSONObject("from")) == null) ? iU2 : s3Var.v(jSONObjectOptJSONObject2, "color", iU2);
        JSONObject jSONObject8 = (JSONObject) colorAnims.get("hover-background-color");
        int iV7 = (jSONObject8 == null || (jSONObjectOptJSONObject = jSONObject8.optJSONObject("to")) == null) ? iU2 : s3Var.v(jSONObjectOptJSONObject, "color", iU2);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        kotlin.jvm.internal.o.d(valueAnimatorOfFloat);
        u(valueAnimatorOfFloat, info);
        valueAnimatorOfFloat.addUpdateListener(new h4(info.c(), iY3, iU3, colorAnims, iV, i16, iV2, iV3, iV4, iV5, iV6, iV7));
        ((ArrayList) info.b()).add(valueAnimatorOfFloat);
        valueAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("processColorAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final void o(Animator animator, a1 a1Var) {
        SnsMethodCalculate.markStartTimeMs("processCustomRepeatAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Utils", "processCustomRepeatAnimation, animationID:" + a1Var.a().optString("animationId"), null);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(a1Var.a().optLong("common-start-delay"));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(a1Var.a().optLong("repeat-interval"));
        animator.addListener(new i4(a1Var));
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animator, valueAnimatorOfFloat2);
        animatorSet.addListener(new k4(f0Var, a1Var, new kotlin.jvm.internal.c0(), animatorSet, animator));
        valueAnimatorOfFloat.addListener(new j4(animatorSet));
        ((ArrayList) a1Var.b()).add(valueAnimatorOfFloat);
        ((ArrayList) a1Var.b()).add(animatorSet);
        valueAnimatorOfFloat.start();
        SnsMethodCalculate.markEndTimeMs("processCustomRepeatAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final void p(Map rotateAnimation, a1 info) {
        SnsMethodCalculate.markStartTimeMs("processRotateAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(rotateAnimation, "rotateAnimation");
        kotlin.jvm.internal.o.g(info, "info");
        JSONObject jSONObject = (JSONObject) rotateAnimation.get("rotatex");
        double dOptDouble = jSONObject != null ? jSONObject.optDouble("from", 0.0d) : 0.0d;
        JSONObject jSONObject2 = (JSONObject) rotateAnimation.get("rotatex");
        double dOptDouble2 = jSONObject2 != null ? jSONObject2.optDouble("to", 0.0d) : 0.0d;
        JSONObject jSONObject3 = (JSONObject) rotateAnimation.get("rotatey");
        double dOptDouble3 = jSONObject3 != null ? jSONObject3.optDouble("from", 0.0d) : 0.0d;
        JSONObject jSONObject4 = (JSONObject) rotateAnimation.get("rotatey");
        double dOptDouble4 = jSONObject4 != null ? jSONObject4.optDouble("to", 0.0d) : 0.0d;
        JSONObject jSONObject5 = (JSONObject) rotateAnimation.get(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
        double dOptDouble5 = jSONObject5 != null ? jSONObject5.optDouble("from", 0.0d) : 0.0d;
        JSONObject jSONObject6 = (JSONObject) rotateAnimation.get(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
        double dOptDouble6 = jSONObject6 != null ? jSONObject6.optDouble("to", 0.0d) : 0.0d;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        kotlin.jvm.internal.o.d(valueAnimatorOfFloat);
        u(valueAnimatorOfFloat, info);
        valueAnimatorOfFloat.addUpdateListener(new l4(info.c(), dOptDouble, dOptDouble2, dOptDouble3, dOptDouble4, dOptDouble5, dOptDouble6));
        if (k(info)) {
            o(valueAnimatorOfFloat, info);
        } else {
            ((ArrayList) info.b()).add(valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
        }
        SnsMethodCalculate.markEndTimeMs("processRotateAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final void q(Map scaleAnimation, a1 info) {
        SnsMethodCalculate.markStartTimeMs("processScaleAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(scaleAnimation, "scaleAnimation");
        kotlin.jvm.internal.o.g(info, "info");
        JSONObject jSONObject = (JSONObject) scaleAnimation.get("scalex");
        double dOptDouble = jSONObject != null ? jSONObject.optDouble("from", 1.0d) : 1.0d;
        JSONObject jSONObject2 = (JSONObject) scaleAnimation.get("scalex");
        double dOptDouble2 = jSONObject2 != null ? jSONObject2.optDouble("to", 1.0d) : 1.0d;
        JSONObject jSONObject3 = (JSONObject) scaleAnimation.get("scaley");
        double dOptDouble3 = jSONObject3 != null ? jSONObject3.optDouble("from", 1.0d) : 1.0d;
        JSONObject jSONObject4 = (JSONObject) scaleAnimation.get("scaley");
        double dOptDouble4 = jSONObject4 != null ? jSONObject4.optDouble("to", 1.0d) : 1.0d;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        kotlin.jvm.internal.o.d(valueAnimatorOfFloat);
        u(valueAnimatorOfFloat, info);
        valueAnimatorOfFloat.addUpdateListener(new m4(info.c(), dOptDouble, dOptDouble2, dOptDouble3, dOptDouble4));
        if (k(info)) {
            o(valueAnimatorOfFloat, info);
        } else {
            ((ArrayList) info.b()).add(valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
        }
        SnsMethodCalculate.markEndTimeMs("processScaleAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final ColorStateList r(JSONObject obj, int i16) {
        ColorStateList colorStateList;
        SnsMethodCalculate.markStartTimeMs("processTextColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(obj, "obj");
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("hover");
        JSONObject jSONObjectOptJSONObject2 = obj.optJSONObject("disabled");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
            colorStateList = jSONObjectOptJSONObject != null ? new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]}, new int[]{s3.f376019a.y(jSONObjectOptJSONObject, i16), i16}) : jSONObjectOptJSONObject2 != null ? new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{s3.f376019a.y(jSONObjectOptJSONObject2, i16), i16}) : new ColorStateList(new int[][]{new int[0]}, new int[]{i16});
        } else {
            int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[]{-16842910}, new int[0]};
            s3 s3Var = s3.f376019a;
            colorStateList = new ColorStateList(iArr, new int[]{s3Var.y(jSONObjectOptJSONObject, i16), s3Var.y(jSONObjectOptJSONObject2, i16), i16});
        }
        SnsMethodCalculate.markEndTimeMs("processTextColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return colorStateList;
    }

    public final void s(Map transAnims, a1 info, d3 d3Var) {
        SnsMethodCalculate.markStartTimeMs("processTransAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(transAnims, "transAnims");
        kotlin.jvm.internal.o.g(info, "info");
        if (d3Var == null) {
            SnsMethodCalculate.markEndTimeMs("processTransAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return;
        }
        JSONObject jSONObject = (JSONObject) transAnims.get("translatex");
        float fQ = jSONObject != null ? s3.f376019a.q(jSONObject, "from", 0.0f, d3Var) : 0.0f;
        JSONObject jSONObject2 = (JSONObject) transAnims.get("translatex");
        float fQ2 = jSONObject2 != null ? s3.f376019a.q(jSONObject2, "to", 0.0f, d3Var) : 0.0f;
        JSONObject jSONObject3 = (JSONObject) transAnims.get("translatey");
        float fQ3 = jSONObject3 != null ? s3.f376019a.q(jSONObject3, "from", 0.0f, d3Var) : 0.0f;
        JSONObject jSONObject4 = (JSONObject) transAnims.get("translatey");
        float fQ4 = jSONObject4 != null ? s3.f376019a.q(jSONObject4, "to", 0.0f, d3Var) : 0.0f;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        kotlin.jvm.internal.o.d(valueAnimatorOfFloat);
        u(valueAnimatorOfFloat, info);
        valueAnimatorOfFloat.addUpdateListener(new n4(info.c(), fQ, fQ2, fQ3, fQ4));
        if (k(info)) {
            o(valueAnimatorOfFloat, info);
        } else {
            ((ArrayList) info.b()).add(valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
        }
        SnsMethodCalculate.markEndTimeMs("processTransAnimation", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    public final void t(View view, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setColorEnable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(view, "<this>");
        if (z16 != c(view)) {
            view.setTag(R.id.d5g, Boolean.valueOf(z16));
            JSONObject jSONObjectG = g(view);
            if (jSONObjectG == null) {
                SnsMethodCalculate.markEndTimeMs("setColorEnable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
                return;
            }
            s3 s3Var = s3.f376019a;
            int iY = s3Var.y(jSONObjectG, -1);
            if (z16) {
                if (view instanceof TextView) {
                    ((TextView) view).setTextColor(r(jSONObjectG, iY));
                }
                StateListDrawable stateListDrawable = new StateListDrawable();
                if (jSONObjectG.has("background-color")) {
                    m(jSONObjectG, stateListDrawable);
                }
                view.setBackground(stateListDrawable);
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObjectG.optJSONObject("disabled");
                if (jSONObjectOptJSONObject != null) {
                    iY = s3Var.y(jSONObjectOptJSONObject, iY);
                }
                int iU = s3Var.u(jSONObjectG, -1);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectG.optJSONObject("disabled");
                if (jSONObjectOptJSONObject2 != null) {
                    iU = s3Var.u(jSONObjectOptJSONObject2, iU);
                }
                if (view instanceof TextView) {
                    ((TextView) view).setTextColor(iY);
                }
                view.setBackground(new ColorDrawable(iU));
            }
        }
        SnsMethodCalculate.markEndTimeMs("setColorEnable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(android.animation.ValueAnimator r5, uu3.a1 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "setCommonAnimConfig"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r4.k(r6)
            if (r2 != 0) goto L28
            org.json.JSONObject r2 = r6.a()
            java.lang.String r3 = "common-start-delay"
            long r2 = r2.optLong(r3)
            r5.setStartDelay(r2)
            org.json.JSONObject r2 = r6.a()
            java.lang.String r3 = "common-repeat-count"
            int r2 = r2.optInt(r3)
            r5.setRepeatCount(r2)
        L28:
            org.json.JSONObject r2 = r6.a()
            java.lang.String r3 = "common-duration"
            long r2 = r2.optLong(r3)
            r5.setDuration(r2)
            org.json.JSONObject r6 = r6.a()
            java.lang.String r2 = "common-interpolator"
            java.lang.String r6 = r6.optString(r2)
            java.lang.String r2 = "optString(...)"
            kotlin.jvm.internal.o.f(r6, r2)
            java.lang.String r2 = "toCommonInterpolator"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            int r3 = r6.hashCode()
            switch(r3) {
                case -1965087616: goto L7e;
                case -1310316109: goto L70;
                case -1102672091: goto L61;
                case 1330629787: goto L53;
                default: goto L52;
            }
        L52:
            goto L8c
        L53:
            java.lang.String r3 = "easeInOut"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L5c
            goto L8c
        L5c:
            android.view.animation.Interpolator r6 = r4.e()
            goto L90
        L61:
            java.lang.String r3 = "linear"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L6b
            goto L8c
        L6b:
            android.view.animation.Interpolator r6 = r4.h()
            goto L90
        L70:
            java.lang.String r3 = "easeIn"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L79
            goto L8c
        L79:
            android.view.animation.Interpolator r6 = r4.d()
            goto L90
        L7e:
            java.lang.String r3 = "easeOut"
            boolean r6 = r6.equals(r3)
            if (r6 != 0) goto L87
            goto L8c
        L87:
            android.view.animation.Interpolator r6 = r4.f()
            goto L90
        L8c:
            android.view.animation.Interpolator r6 = r4.h()
        L90:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            android.animation.TimeInterpolator r6 = (android.animation.TimeInterpolator) r6
            r5.setInterpolator(r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.p4.u(android.animation.ValueAnimator, uu3.a1):void");
    }

    public final void v(View view, JSONObject obj) {
        SnsMethodCalculate.markStartTimeMs("setInfoTag", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(view, "<this>");
        kotlin.jvm.internal.o.g(obj, "obj");
        view.setTag(R.id.d5h, obj);
        SnsMethodCalculate.markEndTimeMs("setInfoTag", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String w(mt3.q qVar, String value) {
        ph5.p0 p0Var;
        String str;
        SnsMethodCalculate.markStartTimeMs("tryGetRefValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        kotlin.jvm.internal.o.g(qVar, "<this>");
        kotlin.jvm.internal.o.g(value, "value");
        ADXml aDXml = qVar.f306790b;
        if (aDXml.mValuesMap == null) {
            SnsMethodCalculate.markEndTimeMs("tryGetRefValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return null;
        }
        String string = wk5.n0.q0(value).toString();
        if (wk5.i0.x(string, "$getValue('", false, 2, null) && wk5.i0.l(string, "')", false)) {
            s3 s3Var = s3.f376019a;
            SnsMethodCalculate.markStartTimeMs("getPREFIX_LENGTH_OF_GET_VALUE", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            SnsMethodCalculate.markEndTimeMs("getPREFIX_LENGTH_OF_GET_VALUE", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            CharSequence charSequenceSubSequence = string.subSequence(11, string.length() - 2);
            Objects.toString(charSequenceSubSequence);
            String str2 = (String) i(qVar, charSequenceSubSequence, aDXml).f319908e;
            str = str2 != null ? str2 : "";
            SnsMethodCalculate.markEndTimeMs("tryGetRefValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return str;
        }
        if (!wk5.i0.w(string, "$getFirstNotBlankValue(", false) || !wk5.i0.l(string, ")", false)) {
            SnsMethodCalculate.markEndTimeMs("tryGetRefValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            return null;
        }
        CharSequence charSequenceSubSequence2 = string.subSequence(23, string.length() - 1);
        SnsMethodCalculate.markStartTimeMs("getParamsInString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        int i17 = 0;
        while (i16 < charSequenceSubSequence2.length()) {
            int i18 = i17 + 1;
            if (charSequenceSubSequence2.charAt(i16) == '\'') {
                arrayList.add(Integer.valueOf(i17));
            }
            i16++;
            i17 = i18;
        }
        if (arrayList.size() % 2 == 1 || arrayList.size() < 1) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Utils", "error! in read quote! " + ((Object) charSequenceSubSequence2), null);
            ph5.p0 p0Var2 = ph5.p0.f327427d;
            SnsMethodCalculate.markEndTimeMs("getParamsInString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            p0Var = p0Var2;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ji5.i iVarK = ji5.p.k(ji5.p.l(0, arrayList.size()), 2);
            int i19 = iVarK.f280342d;
            int i26 = iVarK.f280343e;
            int i27 = iVarK.f280344f;
            if ((i27 > 0 && i19 <= i26) || (i27 < 0 && i26 <= i19)) {
                while (true) {
                    arrayList2.add(charSequenceSubSequence2.subSequence(((Number) arrayList.get(i19)).intValue() + 1, ((Number) arrayList.get(i19 + 1)).intValue()).toString());
                    if (i19 == i26) {
                        break;
                    }
                    i19 += i27;
                }
            }
            SnsMethodCalculate.markEndTimeMs("getParamsInString", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            p0Var = arrayList2;
        }
        Iterator<E> it = p0Var.iterator();
        Object obj = "";
        while (it.hasNext()) {
            oh5.l lVarI = f375976a.i(qVar, (String) it.next(), aDXml);
            Object obj2 = lVarI.f319907d;
            if (((Boolean) obj2).booleanValue()) {
                obj = lVarI.f319908e;
            }
            if (((Boolean) obj2).booleanValue()) {
                break;
            }
        }
        String str3 = (String) obj;
        str = str3 != null ? str3 : "";
        SnsMethodCalculate.markEndTimeMs("tryGetRefValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        return str;
    }
}
