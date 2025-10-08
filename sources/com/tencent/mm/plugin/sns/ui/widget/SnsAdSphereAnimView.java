package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class SnsAdSphereAnimView extends FrameLayout {

    /* renamed from: d */
    public Context f160975d;

    /* renamed from: e */
    public FrameLayout f160976e;

    /* renamed from: f */
    public GLViewContainer f160977f;

    /* renamed from: g */
    public sv3.a f160978g;

    /* renamed from: h */
    public tv3.a f160979h;

    /* renamed from: i */
    public Handler f160980i;

    /* renamed from: m */
    public HandlerThread f160981m;

    /* renamed from: n */
    public Handler f160982n;

    /* renamed from: o */
    public boolean f160983o;

    /* renamed from: p */
    public int f160984p;

    /* renamed from: q */
    public int f160985q;

    /* renamed from: r */
    public int f160986r;

    /* renamed from: s */
    public int f160987s;

    /* renamed from: t */
    public int f160988t;

    /* renamed from: u */
    public boolean f160989u;

    /* renamed from: v */
    public Bitmap f160990v;

    public SnsAdSphereAnimView(Context context) {
        super(context);
        this.f160980i = null;
        this.f160981m = null;
        this.f160983o = false;
        i(context);
    }

    public static /* synthetic */ int a(SnsAdSphereAnimView snsAdSphereAnimView) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        int i16 = snsAdSphereAnimView.f160986r;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        return i16;
    }

    public static /* synthetic */ tv3.a b(SnsAdSphereAnimView snsAdSphereAnimView, tv3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        snsAdSphereAnimView.f160979h = aVar;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        return aVar;
    }

    public static /* synthetic */ Context c(SnsAdSphereAnimView snsAdSphereAnimView) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        Context context = snsAdSphereAnimView.f160975d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        return context;
    }

    public static /* synthetic */ GLViewContainer d(SnsAdSphereAnimView snsAdSphereAnimView) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        GLViewContainer gLViewContainer = snsAdSphereAnimView.f160977f;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        return gLViewContainer;
    }

    public static /* synthetic */ sv3.a e(SnsAdSphereAnimView snsAdSphereAnimView, sv3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        snsAdSphereAnimView.f160978g = aVar;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        return aVar;
    }

    public static /* synthetic */ FrameLayout f(SnsAdSphereAnimView snsAdSphereAnimView) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        FrameLayout frameLayout = snsAdSphereAnimView.f160976e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        return frameLayout;
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdSphereAnimView", "clear", null);
        this.f160989u = false;
        sv3.a aVar = this.f160978g;
        if (aVar != null) {
            aVar.c();
            this.f160978g = null;
        }
        tv3.a aVar2 = this.f160979h;
        if (aVar2 != null) {
            aVar2.c();
            this.f160979h = null;
        }
        HandlerThread handlerThread = this.f160981m;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdSphereAnimView", "exit Thread, hash=" + this.f160981m.hashCode(), null);
        }
        Handler handler = this.f160980i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f160982n.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView.h(int, int):void");
    }

    public void i(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        this.f160975d = context;
        this.f160982n = new Handler(Looper.getMainLooper());
        SnsMethodCalculate.markStartTimeMs("isUseGLAnimView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        boolean z16 = false;
        try {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_longpress_anim_gl, 0);
            boolean z17 = iSa > 0;
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdSphereAnimView", "isUseGLAnimView, exptValue=" + iSa, null);
            SnsMethodCalculate.markEndTimeMs("isUseGLAnimView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
            z16 = z17;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdSphereAnimView", "isUseGLAnimView, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("isUseGLAnimView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        }
        this.f160983o = z16;
        if (z16) {
            GLViewContainer gLViewContainer = new GLViewContainer(context, null);
            this.f160977f = gLViewContainer;
            addView(gLViewContainer, new FrameLayout.LayoutParams(-1, -1));
            if (this.f160981m == null) {
                HandlerThread handlerThread = new HandlerThread("ad_press_anim");
                this.f160981m = handlerThread;
                handlerThread.start();
                this.f160980i = new Handler(this.f160981m.getLooper());
                com.tencent.mm.sdk.platformtools.m2.j("SnsAdSphereAnimView", "new Thread, hash=" + this.f160981m.hashCode(), null);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1572, 16);
        } else {
            this.f160976e = this;
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
    }

    public void j(Bitmap bitmap, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdSphereAnimView", "setData, sceneType=" + i16 + ", duration=" + i17 + ", bmp=" + bitmap, null);
        this.f160989u = false;
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdSphereAnimView", "setData, bmp==null", null);
            SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
            return;
        }
        this.f160990v = bitmap;
        this.f160986r = i16;
        this.f160987s = i17;
        this.f160988t = i18;
        int width = getWidth();
        int height = getHeight();
        if (width != 0 && height != 0) {
            h(width, height);
            SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAdSphereAnimView", "setData, w,h==0", null);
            this.f160989u = true;
            SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        super.onDetachedFromWindow();
        g();
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        super.onLayout(z16, i16, i17, i18, i19);
        getWidth();
        getHeight();
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        super.onMeasure(i16, i17);
        getMeasuredWidth();
        getMeasuredHeight();
        SnsMethodCalculate.markEndTimeMs("onMeasure", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
        super.onSizeChanged(i16, i17, i18, i19);
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdSphereAnimView", "onSizeChanged, w=" + i16 + ", h=" + i17 + ", isAppendAnim=" + this.f160989u, null);
        if (i16 != 0 && i17 != 0 && this.f160989u) {
            h(i16, i17);
        }
        SnsMethodCalculate.markEndTimeMs("onSizeChanged", "com.tencent.mm.plugin.sns.ui.widget.SnsAdSphereAnimView");
    }

    public SnsAdSphereAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160980i = null;
        this.f160981m = null;
        this.f160983o = false;
        i(context);
    }

    public SnsAdSphereAnimView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f160980i = null;
        this.f160981m = null;
        this.f160983o = false;
        i(context);
    }
}
