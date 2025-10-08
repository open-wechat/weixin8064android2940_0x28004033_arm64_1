package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f77436d;

    public e(k6 k6Var) {
        this.f77436d = k6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.AppBrandOnReceiveCacheMsgChannelBatchIPCPull", "checkOrSendOnReceiveCacheMsgChannelBatch appId:%s", this.f77436d.f70470m);
        ((t0) t0.f344539d).h(new d(this), "checkOrSendOnReceiveCacheMsgChannelBatch");
    }
}
