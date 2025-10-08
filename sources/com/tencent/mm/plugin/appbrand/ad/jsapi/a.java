package com.tencent.mm.plugin.appbrand.ad.jsapi;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import dj.k0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ad/jsapi/a;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class a implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        dj.m mVar = (dj.m) n0.c(dj.m.class);
        String value = data.f64406d;
        kotlin.jvm.internal.o.f(value, "value");
        boolean zDa = ((k0) mVar).da("MagicAdMiniProgram", value);
        if (!zDa) {
            m2.e("MicroMsg.JsApiClearAdPushMsg", "db operation failed", null);
        }
        if (rVar != null) {
            rVar.a(new IPCBoolean(zDa));
        }
    }
}
