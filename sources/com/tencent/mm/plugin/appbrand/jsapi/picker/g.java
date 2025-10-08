package com.tencent.mm.plugin.appbrand.jsapi.picker;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f77846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f77848f;

    public g(i iVar, WeakReference weakReference, int i16) {
        this.f77848f = iVar;
        this.f77846d = weakReference;
        this.f77847e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String strD = (String) i.f77852g.get();
        if (x8.K0(strD)) {
            if (a3.p()) {
                try {
                    str = ((IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, h.class)).f64406d;
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppBrand.JsApiGetRegionData", e16, "query updated address path", new Object[0]);
                    str = null;
                }
            } else {
                m2.e("MicroMsg.AppBrand.JsApiGetRegionData", "MMProcessExist==FALSE, will fallback assets file", null);
                str = "";
            }
            if (!x8.K0(str)) {
                m2.j("MicroMsg.AppBrand.JsApiGetRegionData", "read file use updatedAddressPath[%s]", str);
                try {
                    strD = w6.N(str);
                } catch (Exception e17) {
                    m2.n("MicroMsg.AppBrand.JsApiGetRegionData", e17, "read address from file %s", str);
                    strD = null;
                }
            }
            if (x8.K0(strD)) {
                m2.j("MicroMsg.AppBrand.JsApiGetRegionData", "read file use assets", null);
                try {
                    strD = x8.d(a3.f181960a.getAssets().open("address"));
                } catch (Exception e18) {
                    m2.n("MicroMsg.AppBrand.JsApiGetRegionData", e18, "read address from assets", new Object[0]);
                }
            }
            if (x8.K0(strD)) {
                m2.e("MicroMsg.AppBrand.JsApiGetRegionData", "get invalid data", null);
            } else {
                m2.j("MicroMsg.AppBrand.JsApiGetRegionData", "update process shared data, size[%d]", Integer.valueOf(strD.length()));
                i.f77852g.set(strD);
            }
        } else {
            m2.j("MicroMsg.AppBrand.JsApiGetRegionData", "use process shared cache, size[%d]", Integer.valueOf(strD.length()));
        }
        p5 p5Var = (p5) this.f77846d.get();
        if (p5Var == null || !p5Var.isRunning()) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put("data", strD);
        p5Var.a(this.f77847e, this.f77848f.r("ok", map));
    }
}
