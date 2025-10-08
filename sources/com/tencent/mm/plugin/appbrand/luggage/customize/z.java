package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class z extends xc.a implements l21.e {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f80654d;

    public z(AppBrandRuntime appBrandRuntime) {
        this.f80654d = appBrandRuntime;
    }

    @Override // l21.e
    public String Z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (!a0(lVar, str)) {
            return str;
        }
        String str2 = (String) e(str).second;
        return str2 == null ? "" : str2;
    }

    @Override // l21.a
    public boolean a(String str) {
        return str != null && str.startsWith("wxblob://");
    }

    @Override // l21.e
    public boolean a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (lVar == null || str == null || str.length() == 0) {
            return false;
        }
        if (!str.startsWith("wxblob://")) {
            String str2 = (String) e(str).second;
            if (str2 == null) {
                str2 = "";
            }
            if (!str2.startsWith("wxblob://")) {
                return false;
            }
        }
        return true;
    }

    @Override // l21.a
    public Bitmap b(String str, Rect rect, l21.b bVar) {
        t1 t1VarZ;
        r6 privateAbsoluteFile;
        if (!a(str) || (t1VarZ = this.f80654d.Z()) == null || (privateAbsoluteFile = t1VarZ.getPrivateAbsoluteFile((String) e(str).second)) == null || !privateAbsoluteFile.m()) {
            return null;
        }
        String strO = privateAbsoluteFile.o();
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
        t1 t1VarZ = this.f80654d.Z();
        if (t1VarZ == null) {
            cVar.a(null);
        } else {
            cVar.a(t1VarZ.readStream((String) e(str).second));
        }
    }

    public final Pair e(String str) {
        int iLastIndexOf;
        if (!x8.K0(str) && (iLastIndexOf = str.lastIndexOf("wxblob://")) >= 0) {
            return Pair.create(str.substring(0, iLastIndexOf), str.substring(iLastIndexOf));
        }
        return Pair.create(null, null);
    }

    @Override // l21.a
    public String key() {
        return "WxBlobImageReader";
    }
}
