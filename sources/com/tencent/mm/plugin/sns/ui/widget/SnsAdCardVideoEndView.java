package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pa;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMTextureView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SnsAdCardVideoEndView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public pa f160946d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f160947e;

    /* renamed from: f, reason: collision with root package name */
    public View f160948f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f160949g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f160950h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f160951i;

    /* renamed from: m, reason: collision with root package name */
    public View f160952m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f160953n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f160954o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f160955p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f160956q;

    /* renamed from: r, reason: collision with root package name */
    public int f160957r;

    /* renamed from: s, reason: collision with root package name */
    public String f160958s;

    /* renamed from: t, reason: collision with root package name */
    public SnsInfo f160959t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f160960u;

    /* renamed from: v, reason: collision with root package name */
    public long f160961v;

    public SnsAdCardVideoEndView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160958s = "";
        this.f160959t = null;
        this.f160960u = false;
        this.f160961v = 0L;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        LayoutInflater.from(context).inflate(R.layout.cty, this);
        this.f160947e = (ImageView) findViewById(R.id.f42243jc5);
        this.f160948f = findViewById(R.id.or9);
        this.f160949g = (TextView) findViewById(R.id.ora);
        this.f160950h = (TextView) findViewById(R.id.or8);
        this.f160951i = (TextView) findViewById(R.id.or_);
        this.f160952m = findViewById(R.id.hax);
        this.f160953n = (ImageView) findViewById(R.id.haw);
        this.f160954o = (TextView) findViewById(R.id.hav);
        this.f160955p = (TextView) findViewById(R.id.hay);
        this.f160956q = (ImageView) findViewById(R.id.cl6);
        this.f160947e.setBackgroundColor(Color.parseColor("#7f000000"));
        pw3.l0.p0(this.f160949g, R.dimen.a_p);
        pw3.l0.p0(this.f160950h, R.dimen.a_m);
        pw3.l0.p0(this.f160951i, R.dimen.a_o);
        pw3.l0.p0(this.f160954o, R.dimen.a_n);
        pw3.l0.p0(this.f160955p, R.dimen.a_o);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    public static void e(SnsInfo snsInfo, int i16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportVideoEndViewClick", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVideoEndView", "reportVideoEndViewClick snsInfo==null, scene=" + i16, null);
            SnsMethodCalculate.markEndTimeMs("reportVideoEndViewClick", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("clickCount", 1);
            jSONObject2.put("type", 4);
            String uxinfo = snsInfo.getUxinfo();
            boolean z16 = x8.f182599a;
            if (uxinfo == null) {
                uxinfo = "";
            }
            jSONObject.put("extInfo", jSONObject2);
            jSONObject.put("uxinfo", uxinfo);
            jSONObject.put("snsid", snsInfo.field_snsId);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            String string = jSONObject.toString();
            pw3.l0.a("17539", string);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "reportVideoEndViewClick 17539, content=" + string, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVideoEndView", "reportVideoEndViewClick exp:" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportVideoEndViewClick", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    public boolean a(SnsInfo snsInfo) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("checkSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        String snsId = snsInfo.getSnsId();
        if (!TextUtils.isEmpty(this.f160958s) && this.f160958s.equals(snsId)) {
            SnsMethodCalculate.markEndTimeMs("checkSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "checkSnsId changed, old=" + this.f160958s + ", new=" + snsId, null);
        this.f160961v = 0L;
        c(false);
        this.f160958s = snsId;
        this.f160959t = snsInfo;
        this.f160960u = false;
        setBackgroundDrawable(null);
        SnsMethodCalculate.markEndTimeMs("checkSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        return true;
    }

    public final void b() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doReportExpouse", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        if (this.f160959t != null && this.f160946d != null && this.f160961v > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f160961v;
            float f16 = jCurrentTimeMillis - j16;
            int i16 = this.f160946d.f160189d;
            if (f16 > i16) {
                f16 = i16;
            }
            SnsInfo snsInfo = this.f160959t;
            float f17 = f16 / 1000.0f;
            SnsMethodCalculate.markStartTimeMs("reportVideoEndViewExpouse", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            if (snsInfo == null) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVideoEndView", "reportVideoEndViewExpouse snsInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("reportVideoEndViewExpouse", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("exposureDuration", f17);
                    jSONObject2.put("startTimestamp", j16);
                    jSONObject2.put("type", 5);
                    String uxinfo = snsInfo.getUxinfo();
                    boolean z16 = x8.f182599a;
                    if (uxinfo == null) {
                        uxinfo = "";
                    }
                    jSONObject.put("extInfo", jSONObject2);
                    jSONObject.put("uxinfo", uxinfo);
                    jSONObject.put("snsid", snsInfo.field_snsId);
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f160957r);
                    String string = jSONObject.toString();
                    pw3.l0.a("17539", string);
                    com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "reportVideoEndViewExpouse 17539, content=" + string, null);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVideoEndView", "reportVideoEndViewExpouse exp:" + e16.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("reportVideoEndViewExpouse", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            }
            this.f160961v = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("doReportExpouse", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    public void c(boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("hide", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "hide, anim=" + z16, null);
        if (getVisibility() == 0) {
            b();
        }
        if (!z16) {
            setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(250L);
        alphaAnimation.setAnimationListener(new i0(this));
        startAnimation(alphaAnimation);
        SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        pa paVar = this.f160946d;
        if (paVar == null) {
            SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            return;
        }
        if (TextUtils.isEmpty(paVar.f160186a)) {
            this.f160954o.setText(this.f160946d.f160187b);
            this.f160955p.setText(this.f160946d.f160188c);
            if (!TextUtils.isEmpty(this.f160946d.titleImgUrl)) {
                bv3.m.a(this.f160946d.titleImgUrl, this.f160953n);
            }
            View view = this.f160948f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f160952m;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.f160949g.setText(this.f160946d.f160186a);
            this.f160950h.setText(this.f160946d.f160187b);
            this.f160951i.setText(this.f160946d.f160188c);
            View view3 = this.f160948f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f160952m;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/widget/SnsAdCardVideoEndView", "refreshUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (TextUtils.isEmpty(this.f160946d.coverImgUrl)) {
            this.f160956q.setVisibility(8);
        } else {
            this.f160956q.setVisibility(0);
            bv3.m.a(this.f160946d.coverImgUrl, this.f160956q);
        }
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    public void f(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "show, anim=" + z16, null);
        this.f160961v = System.currentTimeMillis();
        if (!z16) {
            setVisibility(0);
            SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setStartOffset(100L);
        alphaAnimation.setDuration(300L);
        setVisibility(0);
        startAnimation(alphaAnimation);
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "onAttachedToWindow", null);
        }
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        super.onDetachedFromWindow();
        if (getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", "onDetachedFromWindow", null);
            b();
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }

    public void setBlurBkg(View view) {
        String str;
        SnsMethodCalculate.markStartTimeMs("setBlurBkg", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        try {
        } catch (Throwable th6) {
            th = th6;
            str = "setBlurBkg";
        }
        if (this.f160960u) {
            SnsMethodCalculate.markEndTimeMs("setBlurBkg", "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmap = view instanceof MMTextureView ? ((MMTextureView) view).getBitmap() : view instanceof com.tencent.mm.plugin.thumbplayer.view.MMTextureView ? ((com.tencent.mm.plugin.thumbplayer.view.MMTextureView) view).getBitmap() : com.tencent.mm.sdk.platformtools.x.W(view);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int width = bitmap.getWidth() / 5;
        int height = bitmap.getHeight() / 5;
        Bitmap bitmapS = com.tencent.mm.sdk.platformtools.x.S(Bitmap.createScaledBitmap(bitmap, width, height, false), 20);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        setBackgroundDrawable(new BitmapDrawable(bitmapS));
        this.f160960u = true;
        StringBuilder sb6 = new StringBuilder("setBlurBkg, totalCost=");
        str = "setBlurBkg";
        try {
            sb6.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
            sb6.append(", captureCost=");
            sb6.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb6.append(", blurCost=");
            sb6.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
            sb6.append(", w=");
            sb6.append(width);
            sb6.append(", h=");
            sb6.append(height);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdCardVideoEndView", sb6.toString(), null);
        } catch (Throwable th7) {
            th = th7;
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdCardVideoEndView", "setBlurBkg, exp=" + th.toString(), null);
            this.f160960u = false;
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView");
    }
}
