package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.e30;
import gf5.fz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class q8 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q8 f176348d = new q8();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String str;
        gj4.g gVar;
        WebViewUI webViewUI;
        Bitmap bitmapD;
        float f16;
        int iG7;
        Bitmap bitmap;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str2 = (String) ((HashMap) msg.f247333a).get("opType");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateStar", "operateStar, op:" + str2, null);
        boolean zB = kotlin.jvm.internal.o.b("addStar", str2);
        gj4.g gVar2 = env.f247399d;
        if (zB) {
            Context context = env.f247396a;
            WebViewUI webViewUI2 = context instanceof WebViewUI ? (WebViewUI) context : null;
            if (webViewUI2 != null) {
                com.tencent.mm.plugin.webview.model.o5.a(webViewUI2.t7(), 33, 1);
                if (webViewUI2.j7() != 16) {
                    webViewUI2.f173807x1.a(false);
                }
                webViewUI2.f173801v2.C(true, 10);
                gVar2.c(msg.f247558c, msg.f247564i + ":ok", null);
                return true;
            }
        } else {
            if (kotlin.jvm.internal.o.b("getSwitch", str2)) {
                HashMap map = new HashMap();
                map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Boolean.valueOf(((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da()));
                gVar2.c(msg.f247558c, msg.f247564i + ":ok", map);
                return true;
            }
            if (kotlin.jvm.internal.o.b("cancelStar", str2)) {
                Context context2 = env.f247396a;
                WebViewUI webViewUI3 = context2 instanceof WebViewUI ? (WebViewUI) context2 : null;
                if (webViewUI3 != null) {
                    com.tencent.mm.plugin.webview.model.o5.a(webViewUI3.t7(), 34, 1);
                    mk4.d dVar = webViewUI3.f173801v2;
                    if (dVar != null) {
                        dVar.B(false);
                    }
                    gVar2.c(msg.f247558c, msg.f247564i + ":ok", null);
                    return true;
                }
            } else if (kotlin.jvm.internal.o.b("addAudio", str2) || kotlin.jvm.internal.o.b("cancelAudio", str2)) {
                Context context3 = env.f247396a;
                WebViewUI webViewUI4 = context3 instanceof WebViewUI ? (WebViewUI) context3 : null;
                if (webViewUI4 != null) {
                    String str3 = (String) ((HashMap) msg.f247333a).get("opParams");
                    if (str3 == null || str3.length() == 0) {
                        gVar2.c(msg.f247558c, msg.f247564i + ":fail", null);
                        return false;
                    }
                    try {
                        lf0.g gVar3 = new lf0.g(str3);
                        String strOptString = gVar3.optString("audioTitle");
                        String strOptString2 = gVar3.optString("audioAuthor");
                        String strOptString3 = gVar3.optString("audioHeadUrl");
                        String strOptString4 = gVar3.optString("listenId");
                        String strOptString5 = gVar3.optString("audioCover");
                        int iOptInt = gVar3.optInt("itemType");
                        WebViewUI webViewUI5 = webViewUI4;
                        String strOptString6 = gVar3.optString("audioCardPos");
                        if (strOptString4 == null || strOptString4.length() == 0) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiOperateStar", "listenId null, opType is " + str2, null);
                            gVar2.c(msg.f247558c, msg.f247564i + ":fail", null);
                            return false;
                        }
                        if (iOptInt != 2 && iOptInt != 3) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiOperateStar", "itemType not right, itemType is " + iOptInt + ", opType is " + str2, null);
                            gVar2.c(msg.f247558c, msg.f247564i + ":fail", null);
                            return false;
                        }
                        lf0.g gVar4 = new lf0.g(strOptString6);
                        try {
                            double dOptDouble = gVar4.optDouble("left", 0.0d);
                            double dOptDouble2 = gVar4.optDouble("top", 0.0d);
                            double dOptDouble3 = gVar4.optDouble("right", 0.0d);
                            double dOptDouble4 = gVar4.optDouble("bottom", 0.0d);
                            str = str2;
                            try {
                                if (kotlin.jvm.internal.o.b("addAudio", str)) {
                                    fz fzVar = new fz();
                                    fzVar.x(strOptString4);
                                    fzVar.z(strOptString);
                                    fzVar.r(strOptString2);
                                    e30 e30Var = new e30();
                                    e30Var.f239493f = strOptString2;
                                    boolean[] zArr = e30Var.f239505u;
                                    zArr[3] = true;
                                    e30Var.f239494g = strOptString3;
                                    zArr[4] = true;
                                    fzVar.f240164z = e30Var;
                                    fzVar.N.put(20, Boolean.TRUE);
                                    fzVar.s(strOptString5);
                                    fzVar.A(iOptInt);
                                    Rect rect = new Rect();
                                    rect.left = (int) dOptDouble;
                                    rect.right = (int) dOptDouble3;
                                    rect.top = (int) dOptDouble2;
                                    rect.bottom = (int) dOptDouble4;
                                    Window window = webViewUI5.getWindow();
                                    View decorView = window != null ? window.getDecorView() : null;
                                    if (decorView != null) {
                                        try {
                                            bitmapD = r35.g.d(decorView, (int) (decorView.getWidth() / 1.0f), (int) (decorView.getHeight() / 1.0f), true, Bitmap.Config.RGB_565);
                                            f16 = webViewUI5.getResources().getDisplayMetrics().density;
                                            iG7 = webViewUI5.g7();
                                            webViewUI = webViewUI5;
                                        } catch (OutOfMemoryError e16) {
                                            e = e16;
                                            webViewUI = webViewUI5;
                                        }
                                        try {
                                            int i16 = (int) (rect.left * f16);
                                            int statusBarHeight = ((int) (rect.top * f16)) + iG7 + webViewUI.getStatusBarHeight(0);
                                            int width = bitmapD.getWidth() - i16;
                                            int iHeight = (int) (rect.height() * f16);
                                            if (statusBarHeight > bitmapD.getHeight()) {
                                                statusBarHeight = (int) (rect.top * f16);
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            ThreadLocal threadLocal = je0.c.f279565a;
                                            arrayList.add(Integer.valueOf(iHeight));
                                            arrayList.add(Integer.valueOf(width));
                                            arrayList.add(Integer.valueOf(statusBarHeight));
                                            arrayList.add(Integer.valueOf(i16));
                                            arrayList.add(bitmapD);
                                            Object obj = new Object();
                                            Collections.reverse(arrayList);
                                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOperateStar", "handleMsg", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                                            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOperateStar", "handleMsg", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                                            bitmap = bitmapCreateBitmap;
                                        } catch (OutOfMemoryError e17) {
                                            e = e17;
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateStar", "getBitmapFromTextureView Exception " + e, null);
                                            bitmap = null;
                                            ((ht.k0) ((yt.d3) bv4.n0.c(yt.d3.class))).getClass();
                                            new qv.e(new qv.f(webViewUI)).c0(fzVar, false, rect, bitmap, null);
                                            gVar2.c(msg.f247558c, msg.f247564i + ":ok", null);
                                            return true;
                                        }
                                        ((ht.k0) ((yt.d3) bv4.n0.c(yt.d3.class))).getClass();
                                        new qv.e(new qv.f(webViewUI)).c0(fzVar, false, rect, bitmap, null);
                                    } else {
                                        webViewUI = webViewUI5;
                                    }
                                    bitmap = null;
                                    ((ht.k0) ((yt.d3) bv4.n0.c(yt.d3.class))).getClass();
                                    new qv.e(new qv.f(webViewUI)).c0(fzVar, false, rect, bitmap, null);
                                } else if (kotlin.jvm.internal.o.b("cancelAudio", str)) {
                                    yt.d3 d3Var = (yt.d3) bv4.n0.c(yt.d3.class);
                                    kotlin.jvm.internal.o.d(strOptString4);
                                    ((ht.k0) d3Var).getClass();
                                    new qv.e(new qv.f(webViewUI5)).d0(strOptString4, webViewUI5);
                                }
                                gVar2.c(msg.f247558c, msg.f247564i + ":ok", null);
                                return true;
                            } catch (Exception e18) {
                                e = e18;
                                gVar = gVar2;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOperateStar", "opType is " + str + ", Exception " + e, null);
                                gVar.c(msg.f247558c, msg.f247564i + ":fail", null);
                                return false;
                            }
                        } catch (Exception e19) {
                            e = e19;
                            gVar = gVar2;
                            str = str2;
                        }
                    } catch (Exception e26) {
                        e = e26;
                        str = str2;
                        gVar = gVar2;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOperateStar", "wrong ctx", null);
        gVar2.c(msg.f247558c, msg.f247564i + ":fail", null);
        return false;
    }

    @Override // gj4.q2
    public int b() {
        return i61.s.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "operateStar";
    }
}
