package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class sd {

    /* renamed from: a, reason: collision with root package name */
    public final Context f160548a;

    /* renamed from: b, reason: collision with root package name */
    public SnsInfo f160549b;

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.storage.x f160550c;

    /* renamed from: d, reason: collision with root package name */
    public final SnsAdTouchProgressView f160551d;

    /* renamed from: e, reason: collision with root package name */
    public final f9 f160552e;

    /* renamed from: f, reason: collision with root package name */
    public final int f160553f;

    /* renamed from: h, reason: collision with root package name */
    public final View f160555h;

    /* renamed from: k, reason: collision with root package name */
    public long f160558k;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.ui.widget.b1 f160562o;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f160556i = false;

    /* renamed from: l, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.widget.b1 f160559l = new pd(this);

    /* renamed from: m, reason: collision with root package name */
    public boolean f160560m = false;

    /* renamed from: n, reason: collision with root package name */
    public String f160561n = "";

    /* renamed from: g, reason: collision with root package name */
    public final Handler f160554g = new Handler(Looper.getMainLooper());

    /* renamed from: j, reason: collision with root package name */
    public final Drawable f160557j = new ColorDrawable(Color.parseColor("#1a000000"));

    public sd(Context context, SnsAdTouchProgressView snsAdTouchProgressView, f9 f9Var, int i16, View view) {
        this.f160548a = context;
        this.f160551d = snsAdTouchProgressView;
        this.f160552e = f9Var;
        this.f160553f = i16;
        this.f160555h = view;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.storage.x a(sd sdVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        com.tencent.mm.plugin.sns.storage.x xVar = sdVar.f160550c;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        return xVar;
    }

    public static /* synthetic */ View b(sd sdVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        View view = sdVar.f160555h;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        return view;
    }

    public static /* synthetic */ SnsInfo c(sd sdVar) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        SnsInfo snsInfo = sdVar.f160549b;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        return snsInfo;
    }

    public static void f(SnsInfo snsInfo, int i16, int i17, int i18) throws JSONException {
        String str = "";
        SnsMethodCalculate.markStartTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", snsInfo.field_snsId + "");
            String str2 = snsInfo.getAdInfo().uxInfo;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 != null) {
                str = str2;
            }
            jSONObject.put("uxinfo", str);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i18);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            jSONObject2.put("pressTotalTime", i17);
            jSONObject.put("extInfo", jSONObject2);
            String string = jSONObject.toString();
            pw3.l0.a("timeline_fullcard_longpress_action", string);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "reportAction, content=" + string + ", channel=timeline_fullcard_longpress_action", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "reportAction, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAction", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
    }

    public void d() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("disableLongPressGestureView", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        SnsAdTouchProgressView snsAdTouchProgressView = this.f160551d;
        if (snsAdTouchProgressView != null && snsAdTouchProgressView.getVisibility() != 8) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "disableLongPressGestureView, w=" + snsAdTouchProgressView.getWidth() + ", h=" + snsAdTouchProgressView.getHeight(), null);
            SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdTouchProgressView", "clear", null);
            snsAdTouchProgressView.f160996h.removeCallbacksAndMessages(null);
            SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView");
            snsAdTouchProgressView.setVisibility(8);
            SnsAdInteractionTagView.b(2, 2, this.f160549b);
        }
        SnsMethodCalculate.markEndTimeMs("disableLongPressGestureView", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
    }

    public void e() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("enableLongPressGestureView", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
        SnsAdTouchProgressView snsAdTouchProgressView = this.f160551d;
        if (snsAdTouchProgressView != null && snsAdTouchProgressView.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdPressGestureCtrl", "enableLongPressGestureView, scene=" + this.f160553f, null);
            snsAdTouchProgressView.setVisibility(0);
            SnsAdInteractionTagView.b(2, 1, this.f160549b);
        }
        SnsMethodCalculate.markEndTimeMs("enableLongPressGestureView", "com.tencent.mm.plugin.sns.ui.SnsAdPressGestureCtrl");
    }
}
