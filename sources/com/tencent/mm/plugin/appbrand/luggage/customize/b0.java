package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class b0 extends xc.a implements l21.e {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f80617d;

    public b0(AppBrandRuntime appBrandRuntime) {
        this.f80617d = appBrandRuntime;
    }

    @Override // l21.e
    public String Z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (!a0(lVar, str)) {
            return str;
        }
        return str + "?appId=" + lVar.getAppId();
    }

    @Override // l21.a
    public boolean a(String str) {
        return (str == null || !str.startsWith("wxfile://") || str.startsWith("wxfile://ad")) ? false : true;
    }

    @Override // l21.e
    public boolean a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        return (lVar == null || str == null || str.length() == 0 || !str.startsWith("wxfile://") || str.startsWith("wxfile://ad")) ? false : true;
    }

    @Override // l21.a
    public Bitmap b(String str, Rect rect, l21.b bVar) {
        t1 t1VarZ;
        if (!a(str) || (t1VarZ = this.f80617d.Z()) == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf("?appId=");
        r6 absoluteFile = t1VarZ.getAbsoluteFile((String) Pair.create(str.substring(iLastIndexOf + 7), str.substring(0, iLastIndexOf)).second);
        if (absoluteFile == null || !absoluteFile.m()) {
            return null;
        }
        String strO = absoluteFile.o();
        if (!strO.startsWith("file://")) {
            strO = "file://".concat(strO);
        }
        return wt0.d0.f417016a.f(strO, rect != null ? new n91.a(rect.left, rect.top, rect.width(), rect.height()) : null);
    }

    @Override // xc.a
    public void d(String str, l21.c cVar) {
        if (cVar == null) {
            return;
        }
        t1 t1VarZ = this.f80617d.Z();
        if (t1VarZ == null) {
            cVar.a(null);
            return;
        }
        int iLastIndexOf = str.lastIndexOf("?appId=");
        cVar.a(t1VarZ.readStream((String) Pair.create(str.substring(iLastIndexOf + 7), str.substring(0, iLastIndexOf)).second));
    }

    @Override // l21.a
    public String key() {
        return "WxFileImageReader";
    }
}
