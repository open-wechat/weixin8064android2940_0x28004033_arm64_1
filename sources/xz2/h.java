package xz2;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.chatbot.JsApiGenRedPackageCover;
import com.tencent.mm.plugin.appbrand.jsapi.contact.n;
import com.tencent.mm.plugin.appbrand.jsapi.file.h1;
import com.tencent.mm.plugin.appbrand.jsapi.i2;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.plugin.appbrand.jsapi.r2;
import com.tencent.mm.plugin.appbrand.jsapi.r8;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import u51.s;
import xr.k;
import yr.m3;
import yr.n3;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a */
    public final HashMap f428509a;

    public h() {
        HashMap map = new HashMap();
        this.f428509a = map;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((k) ((n3) n0.c(n3.class))).getClass();
        a(new u5());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new a4());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new r2());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new i2());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new com.tencent.mm.plugin.appbrand.jsapi.n3());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new n());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new h1());
        ((xr.i) ((m3) n0.c(m3.class))).getClass();
        a(new r8());
        s sVar = new s();
        map.put(sVar.k(), new g(sVar));
        ((u41.h) ((com.tencent.mm.plugin.lite.api.i) n0.c(com.tencent.mm.plugin.lite.api.i.class))).getClass();
        JsApiGenRedPackageCover jsApiGenRedPackageCover = new JsApiGenRedPackageCover();
        map.put(jsApiGenRedPackageCover.k(), new g(jsApiGenRedPackageCover));
        m2.j("WxaLiteApp.LiteAppJsApiAppBrandJsApiPool", "init AppBrandServiceJsApiPool takes %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public final void a(j0 api) {
        o.g(api, "api");
        this.f428509a.put(api.k(), new g(api));
    }
}
