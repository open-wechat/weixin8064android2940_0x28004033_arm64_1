package com.tencent.mm.plugin.lite.debug;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;

/* loaded from: classes6.dex */
class d implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        m2.j("MicroMsg.LiteAppDebugInvokeTask", "invoke data = " + bundle.toString(), null);
        ((i) ((g0) n0.c(g0.class))).ae(a3.f181960a, bundle, false, true, null);
        m2.j("MicroMsg.LiteAppDebugInvokeTask", "after start activity", null);
        LiteAppDebugIPCCallbackData liteAppDebugIPCCallbackData = new LiteAppDebugIPCCallbackData();
        liteAppDebugIPCCallbackData.f134958d = "ok";
        rVar.a(liteAppDebugIPCCallbackData);
        m2.j("MicroMsg.LiteAppDebugInvokeTask", "after callback", null);
    }
}
