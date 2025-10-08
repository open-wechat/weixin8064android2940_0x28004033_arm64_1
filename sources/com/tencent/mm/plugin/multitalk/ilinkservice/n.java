package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f140924d;

    /* renamed from: e */
    public final /* synthetic */ c f140925e;

    public n(c cVar, String str) {
        this.f140925e = cVar;
        this.f140924d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140925e;
        if (cVar.f140713a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onOtherDeviceHandle errorcode:%d", -1400);
            cVar.f140713a.F(-1400, this.f140924d);
        }
    }
}
