package com.tencent.mm.plugin.webview.modeltools;

import android.graphics.BitmapFactory;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.webview.luggage.jsapi.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class x0 {

    /* renamed from: a */
    public static long f173306a = 0;

    /* renamed from: b */
    public static int f173307b = -1;

    /* renamed from: c */
    public static boolean f173308c;

    /* renamed from: d */
    public static final Map f173309d = new HashMap();

    public static boolean a(String str) {
        if (x8.K0(str) || !w6.k(str)) {
            m2.j("MicroMsg.WebViewPreviewImgHelper", "checkCurrentPath path is null", null);
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.d(str, options);
        if (options.outWidth <= 1 || options.outHeight <= 1) {
            m2.j("MicroMsg.WebViewPreviewImgHelper", "checkCurrentPath file path invalid: %s", str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1059L, 4L, 1L, false);
            return false;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1059L, 3L, 1L, false);
        m2.j("MicroMsg.WebViewPreviewImgHelper", "checkCurrentPath path: %s", str);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.os.Bundle r16, com.tencent.mm.ui.widget.MMWebView r17, android.os.Bundle r18, boolean r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.modeltools.x0.b(android.os.Bundle, com.tencent.mm.ui.widget.MMWebView, android.os.Bundle, boolean):void");
    }

    public static void c(Map map, MMWebView mMWebView, w0 w0Var) {
        if (mMWebView == null || map == null) {
            if (w0Var != null) {
                ((o1) w0Var).a();
                return;
            }
            return;
        }
        if (f173307b == -1) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_open_xweb_url_to_path_v2, 1);
            f173307b = iSa;
            m2.j("MicroMsg.WebViewPreviewImgHelper", "openXWebUrlToPath %d", Integer.valueOf(iSa));
        }
        if (!(f173307b == 1)) {
            if (w0Var != null) {
                ((o1) w0Var).a();
                return;
            }
            return;
        }
        String str = (String) map.get("current");
        if (x8.K0(str)) {
            if (w0Var != null) {
                ((o1) w0Var).a();
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        String str2 = xj0.b.f424065a;
        StringBuilder sb7 = new StringBuilder();
        String str3 = xj0.b.f424065a;
        sb7.append(str3);
        sb7.append("/");
        sb7.append(new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis())));
        String string = sb7.toString();
        z7 z7VarA = z7.a(str3);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        z7 z7VarA2 = z7.a(string);
        String str5 = z7VarA2.f199965f;
        if (str5 != null) {
            String strK2 = e8.k(str5, false, false);
            if (!str5.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO3 = b3Var.o(z7VarA2, null);
        if (!(z2VarO3.a() ? z2VarO3.f199952a.B(z2VarO3.f199953b) : false)) {
            z2 z2VarO4 = b3Var.o(z7VarA2, z2VarO3);
            if (z2VarO4.a()) {
                z2VarO4.f199952a.t(z2VarO4.f199953b);
            }
        }
        sb6.append(string);
        sb6.append("/reader_");
        sb6.append(rj.k.g(str.getBytes()));
        sb6.append(ResourcesUtils.JPG);
        String string2 = sb6.toString();
        if (!w6.k(string2)) {
            f173308c = mMWebView.x0(str, string2, "", new v0(w0Var, str));
            return;
        }
        m2.j("MicroMsg.WebViewPreviewImgHelper", "getImageBitmapToFile savePath exist", null);
        ((HashMap) f173309d).put(str, string2);
        f173308c = true;
        if (w0Var != null) {
            ((o1) w0Var).b();
        }
    }

    public static String d(String str) {
        if (x8.K0(str) || !f173308c) {
            return null;
        }
        String str2 = (String) ((HashMap) f173309d).get(str);
        if (x8.K0(str2)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1059L, 5L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1059L, 2L, 1L, false);
        }
        return str2;
    }
}
