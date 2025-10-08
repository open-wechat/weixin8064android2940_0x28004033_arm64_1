package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveConfettiView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.qa;
import dz0.w6;
import f12.a1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mx3.t0;
import pp2.f5;
import pp2.z6;
import uq3.p0;
import uq3.q0;
import v52.p3;

/* loaded from: classes4.dex */
public class FinderLivingAnimWrapper extends FrameLayout {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f153867o = 0;

    /* renamed from: d, reason: collision with root package name */
    public Context f153868d;

    /* renamed from: e, reason: collision with root package name */
    public z6 f153869e;

    /* renamed from: f, reason: collision with root package name */
    public String f153870f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f153871g;

    /* renamed from: h, reason: collision with root package name */
    public final Set f153872h;

    /* renamed from: i, reason: collision with root package name */
    public int f153873i;

    /* renamed from: m, reason: collision with root package name */
    public int f153874m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f153875n;

    public FinderLivingAnimWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153871g = false;
        this.f153872h = Collections.synchronizedSet(new HashSet());
        this.f153875n = false;
        c(context);
    }

    public static void a(FinderLivingAnimWrapper finderLivingAnimWrapper, List list) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        finderLivingAnimWrapper.getClass();
        SnsMethodCalculate.markStartTimeMs("prepareConfigIconAsyn", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            while (it.hasNext()) {
                p0 p0Var = (p0) it.next();
                String str = p0Var.iconUrl;
                Set set = finderLivingAnimWrapper.f153872h;
                if (!set.contains(str)) {
                    Bitmap bitmapI = t0.i("adId_mm", p0Var.iconUrl);
                    if (bitmapI != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList.add(bitmapI);
                        arrayList2.add(Integer.valueOf(p0Var.f375001a));
                        set.add(p0Var.iconUrl);
                    } else {
                        bv3.m.d(p0Var.iconUrl, new e0(finderLivingAnimWrapper, p0Var));
                    }
                }
            }
            if (finderLivingAnimWrapper.f153869e != null && arrayList != null && arrayList.size() > 0 && arrayList2.size() > 0) {
                try {
                    ((FinderLiveConfettiView) finderLivingAnimWrapper.f153869e).b(arrayList, arrayList2);
                } catch (Throwable th6) {
                    m2.e("FinderLivingAnimWrapper", "addCustomBitmapsAndRate, exp=" + th6.toString(), null);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("prepareConfigIconAsyn", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
    }

    public static boolean e(q0 q0Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("showLivingAnim", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        boolean z17 = false;
        if (q0Var == null) {
            m2.e("FinderLivingAnimWrapper", "showLivingAnim but adLiveInfo is null, isLivingNow is " + z16, null);
            SnsMethodCalculate.markEndTimeMs("showLivingAnim", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
            return false;
        }
        m2.j("FinderLivingAnimWrapper", "showLivingAnim, isLivingNow=" + z16 + ", showLikeAnimation=" + q0Var.f375010h + ", sdk_int=" + Build.VERSION.SDK_INT, null);
        if (z16 && q0Var.f375010h) {
            z17 = true;
        }
        SnsMethodCalculate.markEndTimeMs("showLivingAnim", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        return z17;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("doClear", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        m2.j("FinderLivingAnimWrapper", "doClear", null);
        try {
            z6 z6Var = this.f153869e;
            if (z6Var != null) {
                ((FinderLiveConfettiView) z6Var).e();
            }
        } catch (Throwable th6) {
            m2.e("FinderLivingAnimWrapper", "doClear, exp=" + Log.getStackTraceString(th6), null);
        }
        try {
            this.f153872h.clear();
        } catch (Throwable th7) {
            m2.e("FinderLivingAnimWrapper", "doClear, exp=" + Log.getStackTraceString(th7), null);
        }
        this.f153871g = false;
        SnsMethodCalculate.markEndTimeMs("doClear", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        this.f153868d = context;
        this.f153873i = is4.a.b(context, 60);
        this.f153874m = is4.a.b(this.f153868d, 35);
        SnsMethodCalculate.markStartTimeMs("listenDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        try {
            if (context instanceof androidx.lifecycle.y) {
                ((androidx.lifecycle.y) context).getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper.1
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onDestroy(androidx.lifecycle.y yVar) {
                        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$1");
                        m2.j("FinderLivingAnimWrapper", "onDestroy", null);
                        FinderLivingAnimWrapper finderLivingAnimWrapper = FinderLivingAnimWrapper.this;
                        int i16 = FinderLivingAnimWrapper.f153867o;
                        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                        finderLivingAnimWrapper.f153875n = true;
                        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                        FinderLivingAnimWrapper finderLivingAnimWrapper2 = FinderLivingAnimWrapper.this;
                        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                        finderLivingAnimWrapper2.b();
                        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
                        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper$1");
                    }
                });
            }
        } catch (Exception e16) {
            m2.e("FinderLivingAnimWrapper", "listenDestroy, exp=" + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("listenDestroy", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 50);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
    }

    public void d(q0 q0Var, String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setAdLiveInfo", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        try {
            this.f153873i = i16;
            this.f153874m = i17;
            m2.j("FinderLivingAnimWrapper", "setAdLiveInfo, snsId=" + str + ", hash=" + hashCode(), null);
            if (!TextUtils.isEmpty(this.f153870f) && !this.f153870f.equals(str)) {
                m2.s("FinderLivingAnimWrapper", "setAdLiveInfo, snsId changed, old=" + this.f153870f + ", new=" + str, null);
                b();
            }
        } catch (Throwable th6) {
            m2.e("FinderLivingAnimWrapper", "setAdLiveInfo, exp=" + Log.getStackTraceString(th6), null);
        }
        if (q0Var == null) {
            m2.e("FinderLivingAnimWrapper", "adLiveInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("setAdLiveInfo", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
            return;
        }
        this.f153870f = str;
        this.f153875n = false;
        if (this.f153869e == null) {
            ((w6) ((f5) n0.c(f5.class))).getClass();
            p3 p3Var = p3.f378610a;
            Context context = this.f153868d;
            kotlin.jvm.internal.o.g(context, "context");
            ((a1) ((qa) n0.c(qa.class))).getClass();
            FinderLiveConfettiView finderLiveConfettiView = new FinderLiveConfettiView(context);
            this.f153869e = finderLiveConfettiView;
            FrameLayout view = finderLiveConfettiView.getView();
            if (view != null) {
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            } else {
                m2.e("FinderLivingAnimWrapper", "mILiveView.getView()==null", null);
            }
        }
        z6 z6Var = this.f153869e;
        if (z6Var != null) {
            int i18 = (int) (q0Var.f375011i * 1000.0f);
            if (i18 <= 0) {
                i18 = 600;
            }
            z6Var.setInterval(i18);
            float f16 = q0Var.f375012j;
            if (f16 > 0.0f) {
                this.f153869e.setScale(f16);
            }
        }
        List<p0> list = q0Var.likeAnimIconList;
        SnsMethodCalculate.markStartTimeMs("prepareIconAsynAndStart", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        if (this.f153869e == null) {
            m2.e("FinderLivingAnimWrapper", "prepareIconAsynAndStart, mILiveView==null", null);
            SnsMethodCalculate.markEndTimeMs("prepareIconAsynAndStart", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new d0(this, list));
            SnsMethodCalculate.markEndTimeMs("prepareIconAsynAndStart", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        }
        SnsMethodCalculate.markEndTimeMs("setAdLiveInfo", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        super.onDetachedFromWindow();
        m2.j("FinderLivingAnimWrapper", "onDetachedFromWindow, snsId=" + this.f153870f + ", hash=" + hashCode(), null);
        this.f153875n = true;
        b();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
        super.setVisibility(i16);
        if (i16 != 0 && this.f153869e != null) {
            m2.j("FinderLivingAnimWrapper", "setVisibility=" + i16 + ", stopAndDestroy", null);
            b();
        }
        SnsMethodCalculate.markEndTimeMs("setVisibility", "com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper");
    }

    public FinderLivingAnimWrapper(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153871g = false;
        this.f153872h = Collections.synchronizedSet(new HashSet());
        this.f153875n = false;
        c(context);
    }
}
