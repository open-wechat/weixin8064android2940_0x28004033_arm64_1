package me4;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dl.e10;
import rg0.j1;

/* loaded from: classes.dex */
public class q0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ int f304589d;

    /* renamed from: e */
    public final /* synthetic */ WCPayWalletBufferEvent f304590e;

    /* renamed from: f */
    public final /* synthetic */ r0 f304591f;

    public q0(r0 r0Var, int i16, WCPayWalletBufferEvent wCPayWalletBufferEvent) {
        this.f304591f = r0Var;
        this.f304589d = i16;
        this.f304590e = wCPayWalletBufferEvent;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.i();
        j1.n().f345592b.s(1767, this);
        WCPayWalletBufferEvent wCPayWalletBufferEvent = this.f304590e;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.HandleWCPayWalletBufferListener", "check jsapi error: %s, %s", Integer.valueOf(i17), str);
            e10 e10Var = wCPayWalletBufferEvent.f52293h;
            e10Var.f212675a = -1;
            e10Var.f212677c.run();
            return;
        }
        String str2 = wCPayWalletBufferEvent.f52292g.f212545j;
        this.f304591f.getClass();
        int i18 = this.f304589d;
        if (i18 == 1) {
            j1.i();
            j1.u().d().x(y2.USERINFO_WCPAY_WALLET_BUFFER_CN_STRING_SYNC, str2);
        } else if (i18 == 2) {
            j1.i();
            j1.u().d().x(y2.USERINFO_WCPAY_WALLET_BUFFER_MY_STRING_SYNC, str2);
        } else if (i18 == 4) {
            j1.i();
            j1.u().d().x(y2.USERINFO_WCPAY_WALLET_BUFFER_ZA_STRING_SYNC, str2);
        } else if (i18 == 8) {
            j1.i();
            j1.u().d().x(y2.USERINFO_WCPAY_WALLET_BUFFER_HK_STRING_SYNC, str2);
        }
        wCPayWalletBufferEvent.f52293h.f212677c.run();
    }
}
