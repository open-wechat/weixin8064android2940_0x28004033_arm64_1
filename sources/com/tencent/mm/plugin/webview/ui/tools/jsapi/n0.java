package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.page.ee;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes6.dex */
public final class n0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f175162d = new n0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        double dDoubleValue;
        Bitmap bitmapB0;
        Window window;
        View decorView;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("key_gaussian_ui_appid", com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "appId"));
        bundle.putString("key_gaussian_ui_username", com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "userName"));
        bundle.putInt("key_gaussian_ui_scene", com.tencent.mm.plugin.websearch.o1.d(msg.f247333a, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, x31.b.CTRL_INDEX));
        bundle.putString("key_gaussian_ui_path", com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "relativeURL"));
        Context context = env.f247396a;
        kotlin.jvm.internal.o.g(context, "context");
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        double height = (mMActivity == null || (window = mMActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? context.getResources().getDisplayMetrics().heightPixels : decorView.getHeight();
        String strE = com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "modalHeightRatio");
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            dDoubleValue = 0.75d;
        } else {
            try {
                dDoubleValue = Double.valueOf(strE).doubleValue();
            } catch (Exception unused) {
            }
        }
        Double dValueOf = Double.valueOf(dDoubleValue);
        double dDoubleValue2 = dValueOf.doubleValue();
        if (!(dDoubleValue2 > 0.0d && dDoubleValue2 < 1.0d)) {
            dValueOf = null;
        }
        bundle.putInt("key_gaussian_ui_height", (int) (height * (dValueOf != null ? dValueOf.doubleValue() : 0.75d)));
        bundle.putBoolean("key_gaussian_ui_fullscreen", com.tencent.mm.plugin.websearch.o1.c(msg.f247333a, "allowFullScreen", false));
        boolean zC = com.tencent.mm.plugin.websearch.o1.c(msg.f247333a, "blurMask", true);
        bundle.putBoolean("key_gaussian_ui_blurmask", zC);
        if (zC) {
            Context context2 = env.f247396a;
            if (!(context2 instanceof Activity)) {
                context2 = null;
            }
            if (context2 != null) {
                bitmapB0 = com.tencent.mm.sdk.platformtools.x.B0(ee.b(((Activity) context2).getWindow().getDecorView().getRootView()), 0.1f, 0.1f, true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenEmbeddedWeApp", "context is " + env.f247396a + ", which is unavailable to build Screen Shot.", null);
                bitmapB0 = null;
            }
            bundle.putBinder("key_gaussian_ui_scrrenshot", bitmapB0 != null ? new m0(bitmapB0) : null);
        }
        bundle.putString("key_gaussian_ui_style", com.tencent.mm.plugin.websearch.o1.e(msg.f247333a, "style"));
        intent.putExtras(bundle);
        oq4.l.j(env.f247396a, "webview", ".luggage.ipc.GaussianBlurProxyUI", intent, null);
        env.f247399d.c(msg.f247558c, "openEmbeddedWeApp: ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 486;
    }

    @Override // gj4.q2
    public String c() {
        return "openEmbeddedWeApp";
    }
}
