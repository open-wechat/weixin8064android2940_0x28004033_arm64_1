package me4;

import com.tencent.mm.autogen.events.WCPayWalletBufferEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dl.d10;
import dl.e10;
import nt0.w1;
import rg0.j1;

/* loaded from: classes.dex */
public class r0 extends com.tencent.mm.sdk.event.n {
    public r0() {
        super(0);
    }

    public final void b(WCPayWalletBufferEvent wCPayWalletBufferEvent, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.HandleWCPayWalletBufferListener", "do check pay jsapi", null);
        j1.i();
        j1.n().f345592b.a(1767, u0Var);
        d10 d10Var = wCPayWalletBufferEvent.f52292g;
        m2.j("MicroMsg.HandleWCPayWalletBufferListener", "appId: %s, \nnonce: %s, \ntimestamp: %s, \npackage: %s, \nsign: %s, \nsignType: %s, \nurl: %s", d10Var.f212536a, d10Var.f212541f, d10Var.f212537b, d10Var.f212538c, d10Var.f212539d, d10Var.f212540e, d10Var.f212542g);
        kf4.a aVar = new kf4.a(d10Var.f212536a, d10Var.f212541f, d10Var.f212537b, d10Var.f212538c, d10Var.f212539d, d10Var.f212540e, d10Var.f212542g);
        j1.i();
        j1.n().f345592b.g(aVar);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WCPayWalletBufferEvent wCPayWalletBufferEvent = (WCPayWalletBufferEvent) iEvent;
        j1.i();
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        int iN = w1.n();
        e10 e10Var = wCPayWalletBufferEvent.f52293h;
        e10Var.f212675a = 0;
        if (iN == 4) {
            d10 d10Var = wCPayWalletBufferEvent.f52292g;
            if (iIntValue == d10Var.f212544i) {
                if ("fetch".equals(d10Var.f212543h)) {
                    m2.j("MicroMsg.HandleWCPayWalletBufferListener", "do fetch", null);
                    String str = "";
                    if (iIntValue == 1) {
                        j1.i();
                        str = (String) j1.u().d().m(y2.USERINFO_WCPAY_WALLET_BUFFER_CN_STRING_SYNC, "");
                    } else if (iIntValue == 2) {
                        j1.i();
                        str = (String) j1.u().d().m(y2.USERINFO_WCPAY_WALLET_BUFFER_MY_STRING_SYNC, "");
                    } else if (iIntValue == 4) {
                        j1.i();
                        str = (String) j1.u().d().m(y2.USERINFO_WCPAY_WALLET_BUFFER_ZA_STRING_SYNC, "");
                    } else if (iIntValue == 8) {
                        j1.i();
                        str = (String) j1.u().d().m(y2.USERINFO_WCPAY_WALLET_BUFFER_HK_STRING_SYNC, "");
                    }
                    if (x8.K0(str)) {
                        m2.j("MicroMsg.HandleWCPayWalletBufferListener", "fetch empty buffer", null);
                        e10Var.f212675a = -2;
                    } else {
                        b(wCPayWalletBufferEvent, new p0(this, wCPayWalletBufferEvent, str));
                    }
                } else if ("save".equals(d10Var.f212543h)) {
                    m2.j("MicroMsg.HandleWCPayWalletBufferListener", "do save", null);
                    b(wCPayWalletBufferEvent, new q0(this, iIntValue, wCPayWalletBufferEvent));
                } else {
                    m2.j("MicroMsg.HandleWCPayWalletBufferListener", "wrong action: %s", d10Var.f212543h);
                    e10Var.f212675a = -1;
                }
                return false;
            }
            m2.j("MicroMsg.HandleWCPayWalletBufferListener", "wrong region, client: %s, req: %s", Integer.valueOf(iIntValue), Integer.valueOf(d10Var.f212544i));
            e10Var.f212675a = -1;
        } else {
            m2.j("MicroMsg.HandleWCPayWalletBufferListener", "wrong type: %s", Integer.valueOf(iN));
            e10Var.f212675a = -1;
        }
        e10Var.f212677c.run();
        return false;
    }
}
