package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.jsapi.ue;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.plugin.appbrand.jsruntime.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f28934a;

    public g(f fVar, com.tencent.mm.plugin.appbrand.jsruntime.r rVar) {
        this.f28934a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public void a(String str, String str2) {
        m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "hy: on exception! message: %s, stacktrace %s", str, str2);
        ue.a(this.f28934a, "onError", String.format("{'message':'%s', 'stack': '%s'}", w2.a(str), w2.a(str2)), 0);
        List list = (List) ((HashMap) fc1.b.f227708a.f227709a).get(KSProcessWeAppLaunch.NAME);
        if (list != null && list.size() > 0) {
            s.e.a(list.get(0));
            throw null;
        }
    }
}
