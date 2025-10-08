package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.page.m5;

/* loaded from: classes8.dex */
public class l0 extends xc.a implements l21.e {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f80634d;

    public l0(AppBrandRuntime appBrandRuntime) {
        this.f80634d = appBrandRuntime;
    }

    @Override // l21.e
    public String Z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (!a0(lVar, str)) {
            return str;
        }
        return "wxapkg://icon?appId=" + lVar.getAppId() + "&path=" + Uri.encode(str);
    }

    @Override // l21.a
    public boolean a(String str) {
        return str != null && str.startsWith("wxapkg://");
    }

    @Override // l21.e
    public boolean a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        return (lVar == null || str == null || str.length() == 0 || str.startsWith("wxapkg://") || str.startsWith("http://") || str.startsWith("https://") || str.startsWith("wxfile://") || str.contains("://")) ? false : true;
    }

    @Override // l21.a
    public Bitmap b(String str, Rect rect, l21.b bVar) {
        if (!a(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String str2 = (String) Pair.create(uri.getQueryParameter("appId"), uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH)).second;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        Bitmap bitmapB = m5.b(this.f80634d, Uri.decode(str2));
        return rect != null ? new n91.b(rect.left, rect.top, rect.width(), rect.height()).c(bitmapB) : bitmapB;
    }

    @Override // xc.a
    public void d(String str, l21.c cVar) {
        if (cVar == null) {
            return;
        }
        Uri uri = Uri.parse(str);
        String str2 = (String) Pair.create(uri.getQueryParameter("appId"), uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH)).second;
        if (TextUtils.isEmpty(str2)) {
            cVar.a(null);
        } else {
            cVar.a(u9.q(this.f80634d, str2));
        }
    }

    @Override // l21.a
    public String key() {
        return "WxaPkgImageReader";
    }
}
