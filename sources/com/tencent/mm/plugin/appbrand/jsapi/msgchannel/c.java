package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f77433d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandOnReceiveCacheMsgChannelBatchIPCMessage f77434e;

    public c(k6 k6Var, AppBrandOnReceiveCacheMsgChannelBatchIPCMessage appBrandOnReceiveCacheMsgChannelBatchIPCMessage) {
        this.f77433d = k6Var;
        this.f77434e = appBrandOnReceiveCacheMsgChannelBatchIPCMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCMessage", "run task and dispatch", null);
        new g().x((c0) this.f77433d.f70473p, this.f77434e.f77430f);
    }
}
