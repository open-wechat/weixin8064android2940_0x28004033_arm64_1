package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/wccoin/o;", "Lcom/tencent/mm/ipcinvoker/i;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCLong;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class o implements com.tencent.mm.ipcinvoker.i<Bundle, IPCLong> {

    /* renamed from: d, reason: collision with root package name */
    public final String f78847d = "MicroMsg.JsApiGetWCCoinBalance";

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((df4.y) ((af4.i) j1.s(af4.i.class))).b(new n(this, callback));
    }
}
