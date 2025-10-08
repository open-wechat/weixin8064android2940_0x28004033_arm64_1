package com.tencent.mm.plugin.wxpay;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.m1;
import cq2.l0;
import df4.y;
import dq2.o;
import iw1.c0;
import iw1.e0;
import jm4.q;
import ol1.u;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class g extends w implements qm4.f {

    /* renamed from: d */
    public boolean f178353d = false;

    /* renamed from: e */
    public boolean f178354e = false;

    /* renamed from: f */
    public final ma5.i f178355f = new ma5.i(new e(this));

    /* renamed from: g */
    public final IListener f178356g;

    /* renamed from: h */
    public final IListener f178357h;

    public g() {
        final b0 b0Var = b0.f50648d;
        this.f178356g = new PluginWxPay$2(this, b0Var);
        this.f178357h = new IListener<ExptChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.wxpay.PluginWxPay$3
            {
                this.__eventId = -31521245;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_byp_sync_paymsg, false);
                g gVar = this.f178347d;
                if (zNa != gVar.f178353d) {
                    m2.j("MicroMsg.PluginWxPay", "update enableBypSync to %s", Boolean.valueOf(zNa));
                    gVar.f178353d = zNa;
                    ((nl1.d) ((u) n0.c(u.class))).da(gVar.f178353d);
                }
                return false;
            }
        };
    }

    public m1 aa() {
        if (j1.a()) {
            return (m1) this.f178355f.a();
        }
        throw new nt0.c();
    }

    public void da() {
        o oVar = (o) j1.s(o.class);
        if (oVar.W7() == 0) {
            oVar.prepare();
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.PluginWxPay", "onAccountInitialized call alive", null);
        this.f178353d = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_byp_sync_paymsg, false);
        ((nl1.d) ((u) n0.c(u.class))).da(this.f178353d);
        this.f178357h.alive();
        this.f178356g.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("MicroMsg.PluginWxPay", "onAccountReleased call dead", null);
        ((o) j1.s(o.class)).cancel();
        this.f178357h.dead();
        this.f178356g.dead();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        l0 l0Var = new l0();
        dq2.h hVar = new dq2.h();
        l0Var.c(hVar);
        j1.q(fq2.a.class, l0Var);
        j1.q(o.class, hVar);
        j1.q(af4.i.class, new y());
        com.tencent.mm.wallet_core.a.h("WXCreditOpenProcess", q.class);
        com.tencent.mm.wallet_core.a.h("WXCreditManagerProcess", jm4.h.class);
        com.tencent.mm.wallet_core.a.h("FingerprintAuth", gq2.b.class);
    }
}
