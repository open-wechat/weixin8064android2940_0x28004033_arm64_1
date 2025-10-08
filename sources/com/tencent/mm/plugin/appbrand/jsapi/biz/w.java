package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class w implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75506d;

    /* renamed from: e */
    public final /* synthetic */ int f75507e;

    /* renamed from: f */
    public final /* synthetic */ f0 f75508f;

    public w(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, f0 f0Var) {
        this.f75506d = lVar;
        this.f75507e = i16;
        this.f75508f = f0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        HashMap map = new HashMap();
        map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Integer.valueOf(iPCInteger != null ? iPCInteger.f64404d : 0));
        f0 f0Var = this.f75508f;
        f0Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        this.f75506d.a(this.f75507e, f0Var.t("ok", map));
    }
}
