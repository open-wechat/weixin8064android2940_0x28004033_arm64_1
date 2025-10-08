package com.tencent.mm.plugin.sns.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class SnsAdLandingPageFloatView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public String f160962d;

    /* renamed from: e, reason: collision with root package name */
    public String f160963e;

    /* renamed from: f, reason: collision with root package name */
    public nx3.b0 f160964f;

    /* renamed from: g, reason: collision with root package name */
    public mx3.g0 f160965g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 f160966h;

    /* renamed from: i, reason: collision with root package name */
    public List f160967i;

    /* renamed from: m, reason: collision with root package name */
    public final Map f160968m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f160969n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f160970o;

    /* renamed from: p, reason: collision with root package name */
    public View f160971p;

    /* renamed from: q, reason: collision with root package name */
    public final AnimatorSet f160972q;

    /* renamed from: r, reason: collision with root package name */
    public final ValueAnimator f160973r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f160974s;

    public SnsAdLandingPageFloatView(Context context) {
        super(context, null);
        this.f160968m = new HashMap();
        this.f160972q = new AnimatorSet();
        this.f160973r = ValueAnimator.ofFloat(1.0f, 0.4f).setDuration(100L);
        this.f160974s = true;
    }

    public static /* synthetic */ View a(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        View view = snsAdLandingPageFloatView.f160971p;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        return view;
    }

    public static /* synthetic */ boolean b(SnsAdLandingPageFloatView snsAdLandingPageFloatView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        snsAdLandingPageFloatView.f160969n = z16;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        return z16;
    }

    public static /* synthetic */ String c(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        String str = snsAdLandingPageFloatView.f160962d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        return str;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 d(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2Var = snsAdLandingPageFloatView.f160966h;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        return a2Var;
    }

    public void e(Bundle bundle, mx3.g0 g0Var) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        if (bundle == null || g0Var == null) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            return;
        }
        try {
            Map map = g0Var.f307532d;
            this.f160962d = bundle.getString("sns_float_component_id");
            this.f160963e = bundle.getString("sns_landing_pages_canvas_ext");
            mx3.g0 g0Var2 = new mx3.g0();
            this.f160965g = g0Var2;
            g0Var2.f307529a = g0Var.f307529a;
            boolean z16 = true;
            g0Var2.f307533e = true;
            g0Var2.f307534f = 0;
            if (bv3.b0.f(map)) {
                nx3.d0 d0Var = (nx3.d0) ((LinkedHashMap) map).get(this.f160962d);
                if (d0Var != null && mx3.z0.r(d0Var.f315134q)) {
                    nx3.b0 b0Var = (nx3.b0) d0Var;
                    this.f160964f = b0Var;
                    this.f160965g.f307531c.add(b0Var);
                    this.f160965g.f307532d.putAll(map);
                    if (this.f160964f.I >= 1) {
                        z16 = false;
                    }
                    this.f160974s = z16;
                }
            }
            f();
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdLandingPageFloatView", "the init from helper has something wrong!!", null);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
    }

    public final void f() {
        int iE;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        if (this.f160965g != null) {
            SnsMethodCalculate.markStartTimeMs("initPage", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            nx3.b0 b0Var = this.f160964f;
            if (b0Var != null) {
                if (b0Var.K > 0) {
                    setBackground(null);
                }
                try {
                    iE = pw3.m0.e(this.f160965g.f307529a, 0);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdLandingPageFloatView", "parseColor exp=" + e16.toString() + ", colorStr=" + this.f160965g.f307529a, null);
                    iE = 0;
                }
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2VarA = sa.a(getContext(), this.f160964f, this, iE);
                this.f160966h = a2VarA;
                SnsMethodCalculate.markStartTimeMs(j61.q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
                a2VarA.f155308f = iE;
                SnsMethodCalculate.markEndTimeMs(j61.q0.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
                View viewV = this.f160966h.v();
                this.f160971p = viewV;
                addView(viewV);
                this.f160966h.f();
                if (this.f160964f.f315115J <= 0) {
                    setOnTouchListener(new o0(this));
                }
            }
            SnsMethodCalculate.markEndTimeMs("initPage", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            SnsMethodCalculate.markStartTimeMs("setSomeData", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            if (this.f160965g != null && !x8.K0(this.f160963e)) {
                Map mapC = da.c(this.f160963e, "adCardItemList", null);
                int i16 = 0;
                while (true) {
                    String str = ".adCardItemList.cardItem";
                    if (i16 > 0) {
                        str = ".adCardItemList.cardItem" + i16;
                    }
                    if (!mapC.containsKey(str + ".cardTpId")) {
                        break;
                    }
                    String str2 = (String) mapC.get(str + ".cardTpId");
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = (String) mapC.get(str + ".cardExt");
                    String str4 = str3 != null ? str3 : "";
                    if (!x8.K0(str2) && !x8.K0(str4)) {
                        ((HashMap) this.f160968m).put(str2, str4);
                    }
                    i16++;
                }
            }
            SnsMethodCalculate.markEndTimeMs("setSomeData", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            ValueAnimator duration = ValueAnimator.ofFloat(0.4f, 0.96f).setDuration(getAnimationTimeFactor() * 200);
            duration.setInterpolator(new OvershootInterpolator());
            ValueAnimator duration2 = ValueAnimator.ofFloat(0.96f, 1.0f).setDuration(getAnimationTimeFactor() * 100);
            duration.addUpdateListener(new j0(this));
            duration2.addUpdateListener(new k0(this));
            Animator[] animatorArr = {duration, duration2};
            AnimatorSet animatorSet = this.f160972q;
            animatorSet.playSequentially(animatorArr);
            animatorSet.addListener(new l0(this));
            m0 m0Var = new m0(this);
            ValueAnimator valueAnimator = this.f160973r;
            valueAnimator.addUpdateListener(m0Var);
            valueAnimator.addListener(new n0(this));
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        if (this.f160965g != null) {
            this.f160966h.K();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
    }

    public List<com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2> getAllComp() {
        SnsMethodCalculate.markStartTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        List<com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2> list = this.f160967i;
        if (list != null) {
            SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.f160967i = arrayList;
        arrayList.add(this.f160966h);
        mx3.z0.e(this.f160967i);
        List<com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2> list2 = this.f160967i;
        SnsMethodCalculate.markEndTimeMs("getAllComp", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        return list2;
    }

    public long getAnimationTimeFactor() {
        SnsMethodCalculate.markStartTimeMs("getAnimationTimeFactor", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        long j16 = this.f160974s ? 1L : 0L;
        SnsMethodCalculate.markEndTimeMs("getAnimationTimeFactor", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        return j16;
    }

    public SnsAdLandingPageFloatView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        this.f160968m = new HashMap();
        this.f160972q = new AnimatorSet();
        this.f160973r = ValueAnimator.ofFloat(1.0f, 0.4f).setDuration(100L);
        this.f160974s = true;
    }

    public SnsAdLandingPageFloatView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, -1);
        this.f160968m = new HashMap();
        this.f160972q = new AnimatorSet();
        this.f160973r = ValueAnimator.ofFloat(1.0f, 0.4f).setDuration(100L);
        this.f160974s = true;
    }
}
