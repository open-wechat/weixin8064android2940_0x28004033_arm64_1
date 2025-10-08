package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.autogen.events.HandleScanResultEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HandleScanResultEvent f88330d;

    public g0(WXCommProvider wXCommProvider, HandleScanResultEvent handleScanResultEvent) {
        this.f88330d = handleScanResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f88330d.e()) {
            return;
        }
        m2.e("MicroMsg.WXCommProvider", "handle scan result failed again", null);
    }
}
