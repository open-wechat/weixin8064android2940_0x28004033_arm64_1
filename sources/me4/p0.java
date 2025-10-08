package me4;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import dl.e10;
import rg0.j1;

/* loaded from: classes.dex */
public class p0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ WCPayWalletBufferEvent f304587d;

    /* renamed from: e */
    public final /* synthetic */ String f304588e;

    public p0(r0 r0Var, WCPayWalletBufferEvent wCPayWalletBufferEvent, String str) {
        this.f304587d = wCPayWalletBufferEvent;
        this.f304588e = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.i();
        j1.n().f345592b.s(1767, this);
        WCPayWalletBufferEvent wCPayWalletBufferEvent = this.f304587d;
        if (i16 == 0 && i17 == 0) {
            e10 e10Var = wCPayWalletBufferEvent.f52293h;
            e10Var.f212676b = this.f304588e;
            e10Var.f212677c.run();
        } else {
            m2.j("MicroMsg.HandleWCPayWalletBufferListener", "check jsapi error: %s, %s", Integer.valueOf(i17), str);
            e10 e10Var2 = wCPayWalletBufferEvent.f52293h;
            e10Var2.f212675a = -1;
            e10Var2.f212677c.run();
        }
    }
}
