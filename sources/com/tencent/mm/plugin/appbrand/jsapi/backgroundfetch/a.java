package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a implements r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f75375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75376e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f75377f;

    public a(c cVar, l lVar, int i16) {
        this.f75377f = cVar;
        this.f75375d = lVar;
        this.f75376e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        c cVar = this.f75377f;
        int i16 = this.f75376e;
        l lVar = this.f75375d;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            m2.j("MicroMsg.AppBrand.JsApiGetBackgroundFetchToken", "getBackgroundFetchToken fail", null);
            lVar.a(i16, cVar.o("fail"));
            return;
        }
        m2.j("MicroMsg.AppBrand.JsApiGetBackgroundFetchToken", "getBackgroundFetchToken success", null);
        String str = iPCString.f64406d;
        HashMap map = new HashMap();
        map.put("token", str);
        m2.j("MicroMsg.AppBrand.JsApiGetBackgroundFetchToken", "getBackgroundFetchToken, token:%s", str);
        lVar.a(i16, cVar.r("ok", map));
    }
}
