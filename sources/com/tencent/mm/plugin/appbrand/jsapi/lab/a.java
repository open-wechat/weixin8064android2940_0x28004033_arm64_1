package com.tencent.mm.plugin.appbrand.jsapi.lab;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class a implements r {

    /* renamed from: d */
    public final /* synthetic */ l f76595d;

    /* renamed from: e */
    public final /* synthetic */ int f76596e;

    /* renamed from: f */
    public final /* synthetic */ d f76597f;

    public a(d dVar, l lVar, int i16) {
        this.f76597f = dVar;
        this.f76595d = lVar;
        this.f76596e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        JsApiGetLabInfo$GetLabInfoResult jsApiGetLabInfo$GetLabInfoResult = (JsApiGetLabInfo$GetLabInfoResult) obj;
        d dVar = this.f76597f;
        int i16 = this.f76596e;
        l lVar = this.f76595d;
        if (jsApiGetLabInfo$GetLabInfoResult == null) {
            lVar.a(i16, dVar.o("fail"));
            return;
        }
        HashMap map = new HashMap();
        map.put("exist", Boolean.valueOf(jsApiGetLabInfo$GetLabInfoResult.f76591d));
        map.put("enabled", Boolean.valueOf(jsApiGetLabInfo$GetLabInfoResult.f76592e));
        lVar.a(i16, dVar.r("ok", map));
    }
}
