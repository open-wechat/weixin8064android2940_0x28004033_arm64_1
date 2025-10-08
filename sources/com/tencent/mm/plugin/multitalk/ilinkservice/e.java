package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.modeltalkroom.MultiTalkGroup;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f140756d;

    /* renamed from: e */
    public final /* synthetic */ c f140757e;

    public e(c cVar, c0 c0Var) {
        this.f140757e = cVar;
        this.f140756d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f140757e;
        if (cVar.f140713a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onInviteOrAcceptTimeout", null);
            MultiTalkGroup multiTalkGroupA = cVar.a(this.f140756d);
            com.tencent.mm.plugin.multitalk.model.v0 v0Var = cVar.f140713a;
            v0Var.getClass();
            com.tencent.mm.plugin.multitalk.model.u0.e(2, com.tencent.mm.plugin.multitalk.model.o2.e(multiTalkGroupA));
            v0Var.j(multiTalkGroupA, k83.e4.Inviting, false, true, true, false);
        }
    }
}
