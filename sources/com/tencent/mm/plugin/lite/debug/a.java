package com.tencent.mm.plugin.lite.debug;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class a implements r {
    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        m2.j("MicroMsg.LiteAppDebug", "IPCInvoker.invokeAsync ret = " + ((LiteAppDebugIPCCallbackData) obj).f134958d, null);
    }
}
