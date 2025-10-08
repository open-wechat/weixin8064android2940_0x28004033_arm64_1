package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.graphics.Bitmap;
import android.graphics.Rect;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import g11.m0;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes8.dex */
public class a0 extends xc.a implements l21.e {
    @Override // l21.e
    public String Z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        a0(lVar, str);
        return str;
    }

    @Override // l21.a
    public boolean a(String str) {
        return str != null && str.startsWith("wxfile://ad");
    }

    @Override // l21.e
    public boolean a0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        if (lVar == null || str == null || str.length() == 0) {
            return false;
        }
        return str.startsWith("wxfile://ad");
    }

    @Override // l21.a
    public Bitmap b(String str, Rect rect, l21.b bVar) throws IOException {
        if (!a(str)) {
            m2.s("MicroMsg.WxFileAdImageReader", "read, not match, url:%s", str);
            return null;
        }
        m0 m0Var = (m0) n0.c(m0.class);
        if (m0Var == null) {
            m2.j("MicroMsg.WxFileAdImageReader", "read, no ad service", null);
            return null;
        }
        ((g11.f) m0Var).getClass();
        Map map = g11.j.f235055a;
        i3 i3Var = g11.i.f235053a;
        if (i3Var == null) {
            m2.j("MicroMsg.WxFileAdImageReader", "read, no ad file system", null);
            return null;
        }
        r6 absoluteFile = i3Var.getAbsoluteFile(str, false);
        if (absoluteFile == null || !absoluteFile.m()) {
            m2.s("MicroMsg.WxFileAdImageReader", "read, file not exist, url:%s", str);
            return null;
        }
        String strO = absoluteFile.o();
        if (!strO.startsWith("file://")) {
            strO = "file://".concat(strO);
        }
        m2.s("MicroMsg.WxFileAdImageReader", "read, url:%s, path:%s", str, strO);
        return wt0.d0.f417016a.f(strO, rect != null ? new n91.a(rect.left, rect.top, rect.width(), rect.height()) : null);
    }

    @Override // xc.a
    public void d(String str, l21.c cVar) {
        if (!a(str)) {
            m2.s("MicroMsg.WxFileAdImageReader", "openRead, not match, url:%s", str);
            return;
        }
        if (cVar == null) {
            return;
        }
        m0 m0Var = (m0) n0.c(m0.class);
        if (m0Var == null) {
            m2.j("MicroMsg.WxFileAdImageReader", "openRead, no ad service", null);
            return;
        }
        ((g11.f) m0Var).getClass();
        Map map = g11.j.f235055a;
        i3 i3Var = g11.i.f235053a;
        if (i3Var == null) {
            m2.j("MicroMsg.WxFileAdImageReader", "openRead, no ad file system", null);
        } else {
            cVar.a(i3Var.readStream(str));
        }
    }

    @Override // l21.a
    public String key() {
        return "WxFileAdImageReader";
    }
}
