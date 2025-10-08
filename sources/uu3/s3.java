package uu3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView;
import com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView;
import com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class s3 {

    /* renamed from: a */
    public static final s3 f376019a = new s3();

    /* renamed from: b */
    public static final Map f376020b = ph5.c1.k(new oh5.l("finder-logo", Integer.valueOf(R.raw.album_ad_finder_link_icon)), new oh5.l("finder-logo-dark", Integer.valueOf(R.raw.album_ad_finder_link_dark_icon)), new oh5.l("weapp-logo", Integer.valueOf(R.raw.album_ad_link_tag_weapp)), new oh5.l("weapp-logo-dark", Integer.valueOf(R.raw.album_ad_link_tag_weapp_dark)));

    public final boolean A(Object obj, di5.l childrenOf, di5.l visit) {
        SnsMethodCalculate.markStartTimeMs("traverseObjByIterable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(childrenOf, "childrenOf");
        kotlin.jvm.internal.o.g(visit, "visit");
        if (obj == null) {
            SnsMethodCalculate.markEndTimeMs("traverseObjByIterable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return true;
        }
        if (((Boolean) visit.invoke(obj)).booleanValue()) {
            SnsMethodCalculate.markEndTimeMs("traverseObjByIterable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return true;
        }
        Iterable iterable = (Iterable) childrenOf.invoke(obj);
        if (iterable != null) {
            for (Object obj2 : iterable) {
                if (obj2 != null) {
                    f376019a.A(obj2, childrenOf, visit);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("traverseObjByIterable", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return false;
    }

    public final void B(JSONObject jSONObject, di5.l childrenOf, di5.l visit) {
        SnsMethodCalculate.markStartTimeMs("traverseObjByJSONArray", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(childrenOf, "childrenOf");
        kotlin.jvm.internal.o.g(visit, "visit");
        if (jSONObject == null) {
            SnsMethodCalculate.markEndTimeMs("traverseObjByJSONArray", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return;
        }
        if (((Boolean) visit.invoke(jSONObject)).booleanValue()) {
            SnsMethodCalculate.markEndTimeMs("traverseObjByJSONArray", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return;
        }
        JSONArray jSONArray = (JSONArray) childrenOf.invoke(jSONObject);
        if (jSONArray != null) {
            ys4.c.d(jSONArray, new r3(childrenOf, visit));
        }
        SnsMethodCalculate.markEndTimeMs("traverseObjByJSONArray", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:492:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:713:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0547 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:740:0x0553 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:745:0x055f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:750:0x056b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0577 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String C(uu3.d3 r19, java.lang.String r20, com.tencent.mm.plugin.sns.storage.SnsInfo r21, android.content.Context r22, int r23) {
        /*
            Method dump skipped, instructions count: 1460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.s3.C(uu3.d3, java.lang.String, com.tencent.mm.plugin.sns.storage.SnsInfo, android.content.Context, int):java.lang.String");
    }

    public final void a(d3 d3Var, Context context, JSONObject jSONObject, AppCompatImageView appCompatImageView, ImageView.ScaleType scaleType) {
        SnsMethodCalculate.markStartTimeMs("applyImage", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getLifecycleScope", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markEndTimeMs("getLifecycleScope", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        kotlinx.coroutines.x0 x0Var = d3Var.f375733e;
        if (x0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new i3(jSONObject, d3Var, appCompatImageView, scaleType, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("applyImage", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(android.content.Context r16, org.json.JSONObject r17, android.widget.TextView r18) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.s3.b(android.content.Context, org.json.JSONObject, android.widget.TextView):boolean");
    }

    public final h3 c(d3 d3Var, Context context, JSONObject jSONObject, float f16, e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("createBulletScreenContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        FrameLayout frameLayout = new FrameLayout(context);
        kotlin.jvm.internal.o.g(context, "context");
        AdBulletScreenView adBulletScreenView = new AdBulletScreenView(context, null);
        er3.a.i();
        er3.a.l();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        frameLayout.addView(adBulletScreenView, layoutParams);
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setAdBulletScreenView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.U = adBulletScreenView;
        SnsMethodCalculate.markEndTimeMs("setAdBulletScreenView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        er3.a.i();
        e3Var.j(-1);
        er3.a.i();
        e3Var.i(-1);
        h3 h3Var = new h3(frameLayout, e3Var, null, null, null, 28, null);
        SnsMethodCalculate.markEndTimeMs("createBulletScreenContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3Var;
    }

    public final h3 d(d3 d3Var, Context context, StateListDrawable stateListDrawable, float f16, JSONObject jSONObject, e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("createComplianceContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bak, (ViewGroup) null);
        ComplianceManagementView complianceManagementView = viewInflate instanceof ComplianceManagementView ? (ComplianceManagementView) viewInflate : null;
        if (complianceManagementView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.Factory", "inflate com.tencent.mm.plugin.sns.R.layout.five_compliance_management error!", null);
            h3 h3Var = new h3(new FrameLayout(context), e3Var, null, null, null, 28, null);
            SnsMethodCalculate.markEndTimeMs("createComplianceContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return h3Var;
        }
        SnsMethodCalculate.markStartTimeMs("resetForDynamicView", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        View view = complianceManagementView.contentView;
        if (view != null) {
            view.setBackground(null);
        }
        View view2 = complianceManagementView.contentView;
        ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = -1;
        }
        View view3 = complianceManagementView.contentView;
        if (view3 != null) {
            view3.requestLayout();
        }
        SnsMethodCalculate.markEndTimeMs("resetForDynamicView", "com.tencent.mm.plugin.sns.ad.download.ComplianceManagementView");
        complianceManagementView.setBackground(stateListDrawable);
        z(d3Var, complianceManagementView, f16, jSONObject);
        complianceManagementView.setPadding(e3Var.e(), e3Var.g(), e3Var.f(), e3Var.d());
        complianceManagementView.setMinimumHeight(e3Var.b());
        complianceManagementView.setMinimumWidth(e3Var.c());
        SnsMethodCalculate.markStartTimeMs("setComplianceView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.f375728J = complianceManagementView;
        SnsMethodCalculate.markEndTimeMs("setComplianceView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        complianceManagementView.setVisibility(8);
        h3 h3Var2 = new h3(complianceManagementView, e3Var, null, null, null, 28, null);
        SnsMethodCalculate.markEndTimeMs("createComplianceContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3Var2;
    }

    public final h3 e(d3 d3Var, JSONObject obj, Context ctx, int i16) throws JSONException, Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("createFlexView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(d3Var, "<this>");
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(ctx, "ctx");
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("configs");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        int iOptInt = jSONObjectOptJSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION, -1);
        SnsMethodCalculate.markStartTimeMs("setDynamicVersion", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.f375738j = iOptInt;
        SnsMethodCalculate.markEndTimeMs("setDynamicVersion", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markStartTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.f375737i = i16;
        SnsMethodCalculate.markEndTimeMs("setSource", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.Factory", "createFlexView " + d3Var.h(), null);
        JSONObject jSONObjectOptJSONObject2 = obj.optJSONObject("layout");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObjectOptJSONObject2.opt(next);
            boolean z16 = objOpt instanceof JSONObject;
            ys4.c cVar = ys4.c.f439223a;
            if (z16) {
                objOpt = cVar.c((JSONObject) objOpt);
            } else if (objOpt instanceof JSONArray) {
                objOpt = cVar.b((JSONArray) objOpt);
            }
            jSONObject.put(next, objOpt);
        }
        B(jSONObject, k3.f375876d, new l3(d3Var));
        if (d3Var.h() >= 101) {
            d3Var.a(jSONObject);
        }
        SnsMethodCalculate.markStartTimeMs("setRootObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.f375743o = jSONObject;
        SnsMethodCalculate.markEndTimeMs("setRootObj", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        SnsMethodCalculate.markStartTimeMs("createFlexViewInternal$default", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        h3 h3VarF = f(d3Var, jSONObject, ctx, false);
        SnsMethodCalculate.markEndTimeMs("createFlexViewInternal$default", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        SnsMethodCalculate.markEndTimeMs("createFlexView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3VarF;
    }

    public final h3 f(d3 d3Var, JSONObject jSONObject, Context context, boolean z16) throws JSONException, Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("createFlexViewInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        h3 h3VarL = l(d3Var, jSONObject, context);
        if (h3VarL == null) {
            SnsMethodCalculate.markEndTimeMs("createFlexViewInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return null;
        }
        if (z16) {
            p4 p4Var = p4.f375976a;
            View viewC = h3VarL.c();
            SnsMethodCalculate.markStartTimeMs("setSubOfMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            kotlin.jvm.internal.o.g(viewC, "<this>");
            viewC.setTag(R.id.pv6, Boolean.TRUE);
            SnsMethodCalculate.markEndTimeMs("setSubOfMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
            if (d3Var.h() >= 101 && kotlin.jvm.internal.o.b(jSONObject.optString("position"), "absolute")) {
                SnsMethodCalculate.markStartTimeMs("getMainElementContainerSubAbsoluteViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                List list = d3Var.C;
                SnsMethodCalculate.markEndTimeMs("getMainElementContainerSubAbsoluteViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                ((ArrayList) list).add(h3VarL.c());
            }
        }
        boolean zB = kotlin.jvm.internal.o.b(jSONObject.optString(gl.d4.COL_ID), "rootContainer");
        if (zB) {
            h3VarL.c().setId(R.id.d5i);
            boolean zB2 = kotlin.jvm.internal.o.b(jSONObject.optString("enable-outer-area-click"), "true");
            SnsMethodCalculate.markStartTimeMs("setEnableOuterAreaClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            d3Var.f375740l = zB2;
            SnsMethodCalculate.markEndTimeMs("setEnableOuterAreaClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            if (jSONObject.has("android-root-margin-top")) {
                Float fValueOf = Float.valueOf(q(jSONObject, "android-root-margin-top", 10.0f, d3Var));
                SnsMethodCalculate.markStartTimeMs("setRootViewMarginTop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                d3Var.f375741m = fValueOf;
                SnsMethodCalculate.markEndTimeMs("setRootViewMarginTop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            }
            if (jSONObject.has("android-root-margin-bottom")) {
                Float fValueOf2 = Float.valueOf(q(jSONObject, "android-root-margin-bottom", 2.0f, d3Var));
                SnsMethodCalculate.markStartTimeMs("setRootViewMarginBottom", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                d3Var.f375742n = fValueOf2;
                SnsMethodCalculate.markEndTimeMs("setRootViewMarginBottom", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            }
        }
        if (jSONObject.has("children")) {
            JSONArray jSONArray = jSONObject.getJSONArray("children");
            kotlin.jvm.internal.o.d(jSONArray);
            ys4.c.d(jSONArray, new m3(d3Var, jSONObject, z16, context, zB, h3VarL));
        }
        SnsMethodCalculate.markEndTimeMs("createFlexViewInternal", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3VarL;
    }

    public final h3 g(d3 d3Var, Context context, JSONObject jSONObject, float f16, e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("createGridElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        MaskImageView maskImageView = new MaskImageView(context);
        z(d3Var, maskImageView, f16, jSONObject);
        h3 h3Var = new h3(maskImageView, e3Var, null, null, null, 28, null);
        SnsMethodCalculate.markEndTimeMs("createGridElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x036c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final uu3.e3 h(uu3.d3 r34, org.json.JSONObject r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.s3.h(uu3.d3, org.json.JSONObject):uu3.e3");
    }

    public final h3 i(d3 d3Var, Context context, JSONObject jSONObject, float f16, e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("createLivingStatusLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        FrameLayout frameLayout = new FrameLayout(context);
        LivingDescBarLayout livingDescBarLayout = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d1, (ViewGroup) null);
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup != null) {
            er3.a.l();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, er3.b.a(21));
            layoutParams.gravity = 8388659;
            layoutParams.leftMargin = er3.b.a(6);
            layoutParams.topMargin = er3.b.a(6);
            frameLayout.addView(viewGroup, layoutParams);
        } else {
            viewGroup = null;
        }
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setLivingStatusLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.P = viewGroup;
        SnsMethodCalculate.markEndTimeMs("setLivingStatusLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.d0, (ViewGroup) null);
        LivingDescBarLayout livingDescBarLayout2 = viewInflate2 instanceof LivingDescBarLayout ? (LivingDescBarLayout) viewInflate2 : null;
        if (livingDescBarLayout2 != null) {
            er3.a.i();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, er3.b.a(30));
            layoutParams2.gravity = 80;
            frameLayout.addView(livingDescBarLayout2, layoutParams2);
            livingDescBarLayout = livingDescBarLayout2;
        }
        SnsMethodCalculate.markStartTimeMs("setLivingDescBar", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.O = livingDescBarLayout;
        SnsMethodCalculate.markEndTimeMs("setLivingDescBar", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        h3 h3Var = new h3(frameLayout, e3Var, null, null, null, 28, null);
        SnsMethodCalculate.markEndTimeMs("createLivingStatusLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3Var;
    }

    public final h3 j(d3 d3Var, Context context, StateListDrawable stateListDrawable, float f16, JSONObject jSONObject, e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("createMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        n3 n3Var = new n3(context, d3Var);
        n3Var.setBackground(stateListDrawable);
        z(d3Var, n3Var, f16, jSONObject);
        n3Var.setPadding(e3Var.e(), e3Var.g(), e3Var.f(), e3Var.d());
        n3Var.setMinimumHeight(e3Var.b());
        n3Var.setMinimumWidth(e3Var.c());
        SnsMethodCalculate.markStartTimeMs("setMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.A = n3Var;
        SnsMethodCalculate.markEndTimeMs("setMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        float fA = e3Var.a();
        SnsMethodCalculate.markStartTimeMs("setMainElementHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        d3Var.B = fA;
        SnsMethodCalculate.markEndTimeMs("setMainElementHeight", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        h3 h3Var = new h3(n3Var, e3Var, null, null, null, 28, null);
        SnsMethodCalculate.markEndTimeMs("createMainElement", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3Var;
    }

    public final h3 k(d3 d3Var, Context context, StateListDrawable stateListDrawable, float f16, JSONObject jSONObject, e3 e3Var) {
        SnsMethodCalculate.markStartTimeMs("createSeparator", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new ColorDrawable(v(jSONObject, "color", context.getResources().getColor(R.color.a4m))));
        if (kotlin.jvm.internal.o.b(jSONObject.optString("separator-direction"), "vertical")) {
            e3Var.j(1);
        } else {
            e3Var.i(1);
        }
        frameLayout.setPadding(e3Var.e(), e3Var.g(), e3Var.f(), e3Var.d());
        h3 h3Var = new h3(frameLayout, e3Var, null, null, null, 28, null);
        SnsMethodCalculate.markEndTimeMs("createSeparator", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return h3Var;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final uu3.h3 l(uu3.d3 r55, org.json.JSONObject r56, android.content.Context r57) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 4654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.s3.l(uu3.d3, org.json.JSONObject, android.content.Context):uu3.h3");
    }

    public final void m(d3 d3Var, JSONObject obj, Context ctx, View view) {
        SnsMethodCalculate.markStartTimeMs("doHideViewForElderMode", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(d3Var, "<this>");
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(view, "view");
        if (obj.optBoolean("hide-for-elder-mode") && pw3.l0.S(ctx)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/DynamicViewFactory", "doHideViewForElderMode", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/DynamicViewFactory$DynamicViewContext;Lorg/json/JSONObject;Landroid/content/Context;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/DynamicViewFactory", "doHideViewForElderMode", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/DynamicViewFactory$DynamicViewContext;Lorg/json/JSONObject;Landroid/content/Context;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("doHideViewForElderMode", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int n(View view) {
        SnsMethodCalculate.markStartTimeMs("getClickTransitionType", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        Object tag = view != null ? view.getTag(R.id.pv4) : null;
        String str = tag instanceof String ? (String) tag : null;
        int i16 = 0;
        if (str != null) {
            switch (str.hashCode()) {
                case -1721484885:
                    if (str.equals("baseType")) {
                        i16 = 3;
                        break;
                    }
                    break;
                case -1255672639:
                    if (str.equals("normalType")) {
                        i16 = 1;
                        break;
                    }
                    break;
                case -1038130864:
                    str.equals("undefined");
                    break;
                case 1475827516:
                    if (str.equals("ordinaryType")) {
                        i16 = 2;
                        break;
                    }
                    break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getClickTransitionType", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return i16;
    }

    public final oh5.l o(d3 d3Var, JSONObject jSONObject) {
        oh5.l lVar;
        SnsMethodCalculate.markStartTimeMs("getCombinedElementWh", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        if (kotlin.jvm.internal.o.b(jSONObject.optString("type"), "gridElement")) {
            com.tencent.mm.plugin.sns.storage.i0 i0Var = d3Var.e().adCombinedGridInfo;
            lVar = i0Var != null && i0Var.b() == 1 ? new oh5.l(Integer.valueOf(er3.b.a(80)), Integer.valueOf(er3.b.a(80))) : new oh5.l(Integer.valueOf(er3.b.a(75)), Integer.valueOf(er3.b.a(75)));
        } else {
            com.tencent.mm.plugin.sns.storage.i0 i0Var2 = d3Var.e().adCombinedGridInfo;
            lVar = i0Var2 != null && i0Var2.b() == 1 ? new oh5.l(Integer.valueOf(er3.b.a(248)), Integer.valueOf(er3.b.a(140))) : new oh5.l(Integer.valueOf(er3.b.a(233)), Integer.valueOf(er3.b.a(132)));
        }
        SnsMethodCalculate.markEndTimeMs("getCombinedElementWh", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return lVar;
    }

    public final int p() {
        Display defaultDisplay;
        SnsMethodCalculate.markStartTimeMs("getMultiImageWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object systemService = context != null ? context.getSystemService("window") : null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        Point point = new Point();
        point.x = displayMetrics.widthPixels;
        point.y = displayMetrics.heightPixels;
        com.tencent.mm.plugin.sns.model.l4.Md(point);
        int iRa = com.tencent.mm.plugin.sns.model.l4.Ra();
        SnsMethodCalculate.markEndTimeMs("getMultiImageWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return iRa;
    }

    public final float q(JSONObject jSONObject, String key, float f16, d3 dynamicCtx) {
        float fFloatValue;
        SnsMethodCalculate.markStartTimeMs("getPxFloat", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(dynamicCtx, "dynamicCtx");
        String strOptString = jSONObject.optString(key);
        if (strOptString == null) {
            SnsMethodCalculate.markEndTimeMs("getPxFloat", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return f16;
        }
        if (wk5.i0.l(strOptString, "rem", true)) {
            String strSubstring = strOptString.substring(0, strOptString.length() - 3);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            Float fE = wk5.g0.e(wk5.n0.q0(strSubstring).toString());
            fFloatValue = fE != null ? fE.floatValue() : 0.0f;
            SnsMethodCalculate.markStartTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            SnsMethodCalculate.markEndTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            f16 = (dynamicCtx.f375729a * fFloatValue) / 750.0f;
        } else if (wk5.i0.l(strOptString, "px", true)) {
            String strSubstring2 = strOptString.substring(0, strOptString.length() - 2);
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            Float fE2 = wk5.g0.e(wk5.n0.q0(strSubstring2).toString());
            fFloatValue = fE2 != null ? fE2.floatValue() : 0.0f;
            Context contextG = dynamicCtx.g();
            SnsMethodCalculate.markStartTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
            float fG = is4.a.g(contextG) * fFloatValue;
            SnsMethodCalculate.markEndTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
            f16 = fG;
        }
        SnsMethodCalculate.markEndTimeMs("getPxFloat", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return f16;
    }

    public final int r(JSONObject jSONObject, String str, int i16, d3 d3Var) {
        float fFloatValue;
        float fG;
        SnsMethodCalculate.markStartTimeMs("getPxOrWrap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        String strOptString = jSONObject.optString(str);
        if (strOptString == null) {
            SnsMethodCalculate.markEndTimeMs("getPxOrWrap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return i16;
        }
        if (kotlin.jvm.internal.o.b(strOptString, "$calculateAdjustedGridWidth()")) {
            i16 = p();
        } else if (kotlin.jvm.internal.o.b(strOptString, "$calculateAdjustedGridMargin()")) {
            i16 = d3Var.e().isCombinedGridAD() ? er3.b.a(4) : er3.b.a(3);
        } else {
            if (wk5.i0.l(strOptString, "rem", true)) {
                String strSubstring = strOptString.substring(0, strOptString.length() - 3);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                Float fE = wk5.g0.e(wk5.n0.q0(strSubstring).toString());
                fFloatValue = fE != null ? fE.floatValue() : 0.0f;
                d3Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                SnsMethodCalculate.markEndTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
                fG = (float) Math.ceil((d3Var.f375729a * fFloatValue) / 750.0f);
            } else if (wk5.i0.l(strOptString, "px", true)) {
                String strSubstring2 = strOptString.substring(0, strOptString.length() - 2);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                Float fE2 = wk5.g0.e(wk5.n0.q0(strSubstring2).toString());
                fFloatValue = fE2 != null ? fE2.floatValue() : 0.0f;
                Context contextG = d3Var.g();
                SnsMethodCalculate.markStartTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
                fG = is4.a.g(contextG) * fFloatValue;
                SnsMethodCalculate.markEndTimeMs("dp2Pix", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$Companion");
            }
            i16 = (int) fG;
        }
        SnsMethodCalculate.markEndTimeMs("getPxOrWrap", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return i16;
    }

    public final float s(int i16, Context context) {
        float fQ;
        SnsMethodCalculate.markStartTimeMs("getScaleSize", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        if (i16 == 1) {
            fQ = 1.0f;
        } else if (i16 != 2) {
            fQ = is4.a.q(context);
            if (oj.M(fQ, is4.a.u(context)) || oj.M(fQ, is4.a.v(context))) {
                fQ = is4.a.t(context);
            }
        } else {
            fQ = is4.a.q(context);
        }
        SnsMethodCalculate.markEndTimeMs("getScaleSize", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return fQ;
    }

    public final boolean t(String str) {
        SnsMethodCalculate.markStartTimeMs("isExprDisplay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        boolean z16 = false;
        if (wk5.i0.w(str, "$getDisplayFlexOrNone('", false) && wk5.i0.l(str, "')", false)) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isExprDisplay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return z16;
    }

    public final int u(JSONObject jSONObject, int i16) {
        SnsMethodCalculate.markStartTimeMs("parseBackgroundColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        int iV = v(jSONObject, "background-color", i16);
        SnsMethodCalculate.markEndTimeMs("parseBackgroundColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return iV;
    }

    public final int v(JSONObject jSONObject, String key, int i16) {
        SnsMethodCalculate.markStartTimeMs("parseColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        int iW = w((oj.C() && jSONObject.has(key.concat("-dark"))) ? jSONObject.optString(key.concat("-dark")) : jSONObject.optString(key), i16);
        SnsMethodCalculate.markEndTimeMs("parseColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return iW;
    }

    public final int w(String str, int i16) {
        int color;
        String string;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("parseColorStr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        if (str != null) {
            try {
                string = wk5.n0.q0(str).toString();
            } catch (Throwable th6) {
                pw3.p.c("ad_dynamic_error", th6);
                com.tencent.mm.sdk.platformtools.m2.s("DynamicView.Factory", "parse color from string failed, return default value!", null);
            }
            if (string != null) {
                if (wk5.i0.w(string, "#", false)) {
                    color = Color.parseColor(str);
                } else if (wk5.i0.w(string, "rgba", true)) {
                    CharSequence charSequenceQ0 = wk5.n0.q0(string.subSequence(4, string.length()));
                    if (charSequenceQ0.length() > 2) {
                        List listB0 = wk5.n0.b0(charSequenceQ0.subSequence(1, charSequenceQ0.length() - 1), new String[]{","}, false, 0, 6, null);
                        if (listB0.size() == 4) {
                            i17 = (((int) (Float.parseFloat(wk5.n0.q0((String) listB0.get(3)).toString()) * 255)) << 24) | (Integer.parseInt(wk5.n0.q0((String) listB0.get(0)).toString()) << 16) | (Integer.parseInt(wk5.n0.q0((String) listB0.get(1)).toString()) << 8);
                            i18 = Integer.parseInt(wk5.n0.q0((String) listB0.get(2)).toString());
                            color = i18 | i17;
                        }
                    }
                    color = i16;
                } else {
                    if (wk5.i0.w(string, "rgb", true)) {
                        CharSequence charSequenceQ02 = wk5.n0.q0(string.subSequence(3, string.length()));
                        if (charSequenceQ02.length() > 2) {
                            List listB02 = wk5.n0.b0(charSequenceQ02.subSequence(1, charSequenceQ02.length() - 1), new String[]{","}, false, 0, 6, null);
                            if (listB02.size() == 3) {
                                i17 = (Integer.parseInt(wk5.n0.q0((String) listB02.get(0)).toString()) << 16) | (-16777216) | (Integer.parseInt(wk5.n0.q0((String) listB02.get(1)).toString()) << 8);
                                i18 = Integer.parseInt(wk5.n0.q0((String) listB02.get(2)).toString());
                                color = i18 | i17;
                            }
                        }
                    }
                    color = i16;
                }
                SnsMethodCalculate.markEndTimeMs("parseColorStr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
                return color;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parseColorStr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return i16;
    }

    public final String x(JSONObject jSONObject, String jsonKey, mt3.q adDataModel) {
        SnsMethodCalculate.markStartTimeMs("parseStringValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        kotlin.jvm.internal.o.g(jsonKey, "jsonKey");
        kotlin.jvm.internal.o.g(adDataModel, "adDataModel");
        String strOptString = jSONObject.optString(jsonKey);
        p4 p4Var = p4.f375976a;
        kotlin.jvm.internal.o.d(strOptString);
        String strW = p4Var.w(adDataModel, strOptString);
        if (strW != null) {
            strOptString = strW;
        }
        if (!kotlin.jvm.internal.o.b(strOptString, "$getCardBottomLogoText()")) {
            SnsMethodCalculate.markEndTimeMs("parseStringValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
            return strOptString;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        SnsMethodCalculate.markStartTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        String string = null;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        } else {
            SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
            SnsInfo snsInfo = adDataModel.f306793e;
            SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
            SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
            int i16 = adDataModel.f306794f;
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ad.model.AdDataModel");
            int iQ = pw3.l0.q(snsInfo, i16, 0);
            ADInfo aDInfo = adDataModel.f306789a;
            if ((aDInfo != null && aDInfo.isWeapp()) || iQ == 1) {
                string = context.getString(R.string.j6j);
            } else if (iQ == 2) {
                string = context.getString(R.string.m6o);
            } else if (iQ == 3) {
                string = context.getString(R.string.clc);
            }
            SnsMethodCalculate.markEndTimeMs("getCardBottomLogoWording", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils");
        }
        SnsMethodCalculate.markEndTimeMs("parseStringValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return string;
    }

    public final int y(JSONObject jSONObject, int i16) {
        SnsMethodCalculate.markStartTimeMs("parseTextColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        int iV = v(jSONObject, "color", i16);
        SnsMethodCalculate.markEndTimeMs("parseTextColor", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        return iV;
    }

    public final void z(d3 d3Var, View view, float f16, JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("setOutlineWithRadius", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
        d3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getResetOutlineViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        List list = d3Var.f375748t;
        SnsMethodCalculate.markEndTimeMs("getResetOutlineViews", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        ((ArrayList) list).add(new f3(view, f16, jSONObject));
        SnsMethodCalculate.markEndTimeMs("setOutlineWithRadius", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory");
    }
}
