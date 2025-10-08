package com.tencent.mm.modelimage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.net.URLDecoder;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f67102a = ph5.o1.a("mp.weixin.qq.com");

    public static final boolean a(String str) {
        Uri uri;
        try {
            uri = Uri.parse(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgSourceUrlUtil", "checkForbidShowSource Uri.parse Exp:%s sourceUrl:%s", e16, str);
            uri = null;
        }
        if (uri == null) {
            return false;
        }
        int iO = x8.O(uri.getQueryParameter("forbidShowSource"), 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgSourceUrlUtil", "checkForbidShowSource " + iO, null);
        return iO == 1;
    }

    public static final void b(Context context, String str, Intent intent, di5.q qVar) {
        Uri uri;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        try {
            uri = Uri.parse(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgSourceUrlUtil", "checkGoToSourceUrl Uri.parse Exp:%s sourceUrl:%s", e16, str);
            uri = null;
        }
        if (!ph5.n0.M(f67102a, uri != null ? uri.getHost() : null)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgSourceUrlUtil", "checkGoToSourceUrl not valid sourceUrl:%s", str);
            return;
        }
        int iO = x8.O(uri != null ? uri.getQueryParameter("item_show_type") : null, -1);
        boolean zBooleanValue = qVar != null ? ((Boolean) qVar.invoke(context, str, Integer.valueOf(iO))).booleanValue() : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgSourceUrlUtil", "checkGoToSourceUrl go : %s openDelegateRet:%b itemShowType:%d", str, Boolean.valueOf(zBooleanValue), Integer.valueOf(iO));
        if (zBooleanValue) {
            return;
        }
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public static final String c(i8 i8Var) {
        if (i8Var == null || x8.K0(i8Var.j())) {
            return null;
        }
        return d(da.c(i8Var.j(), "msg", null));
    }

    public static final String d(Map map) {
        if (map == null) {
            return null;
        }
        String str = (String) map.get(".msg.img.$imgsourceurl");
        if (x8.K0(str)) {
            return null;
        }
        try {
            return URLDecoder.decode(str, rv.f32703b);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImgSourceUrlUtil", "parseImageSourceUrl decodeExp:%s url:%s", e16, str);
            return null;
        }
    }
}
