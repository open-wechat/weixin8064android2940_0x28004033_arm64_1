package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f140933d;

    public o(c cVar) {
        this.f140933d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140933d;
        if (cVar.f140713a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onJoinErrOtherDevice errorcode:%d", -14256);
            cVar.f140713a.F(-14256, null);
        }
    }
}
