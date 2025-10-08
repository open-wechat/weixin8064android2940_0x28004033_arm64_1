package com.tencent.mm.plugin.product.ui;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.r10;
import j61.i2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.d85;

/* loaded from: classes13.dex */
public class w implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m */
    public static int f144559m;

    /* renamed from: d */
    public final Activity f144560d;

    /* renamed from: e */
    public boolean f144561e = false;

    /* renamed from: f */
    public boolean f144562f = false;

    /* renamed from: g */
    public final nf3.j f144563g;

    /* renamed from: h */
    public v f144564h;

    /* renamed from: i */
    public final IListener f144565i;

    public w(Activity activity, v vVar) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f144565i = new IListener<WalletPayResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.product.ui.MallProductHelper$4
            {
                this.__eventId = 520089918;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
                boolean z16 = false;
                if (walletPayResultEvent instanceof WalletPayResultEvent) {
                    r10 r10Var = walletPayResultEvent.f52306g;
                    if (r10Var.f213973e) {
                        m2.f("MicroMsg.MallProductUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                    } else {
                        z16 = true;
                        if (r10Var.f213971c == -1) {
                            w wVar = this.f144395d;
                            if (!wVar.f144562f) {
                                m2.j("MicroMsg.MallProductUI", "MallProduct pay result : ok", null);
                                wVar.a();
                                wVar.f144562f = true;
                            }
                        } else {
                            m2.j("MicroMsg.MallProductUI", "MallProduct pay result : cancel", null);
                        }
                    }
                } else {
                    m2.f("MicroMsg.MallProductUI", "mismatched event", null);
                }
                return z16;
            }
        };
        this.f144560d = activity;
        this.f144563g = mf3.e.aa().da();
        this.f144564h = vVar;
    }

    public final void a() {
        nf3.k kVarFa = mf3.e.aa().fa();
        d85 d85VarH = this.f144563g.h();
        kVarFa.getClass();
        if (d85VarH != null && !x8.K0(d85VarH.f397221e) && !d85VarH.f397221e.contains(";")) {
            ArrayList arrayList = (ArrayList) kVarFa.f310918a;
            arrayList.remove(d85VarH.f397221e);
            arrayList.add(d85VarH.f397221e);
            kVarFa.a();
        }
        Intent intent = new Intent(this.f144560d, (Class<?>) MallProductUI.class);
        intent.putExtra("key_go_finish", true);
        intent.addFlags(67108864);
        Activity activity = this.f144560d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/product/ui/MallProductHelper", "doSuccessFinish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/product/ui/MallProductHelper", "doSuccessFinish", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void b(int i16, int i17, Intent intent) {
        nf3.j jVar = this.f144563g;
        if (i16 == 1) {
            if (i17 != -1 || intent == null) {
                return;
            }
            jVar.s(intent);
            v vVar = this.f144564h;
            if (vVar != null) {
                vVar.a(0, 0, "");
            }
            rg0.j1.i();
            s1 s1Var = rg0.j1.n().f345592b;
            nf3.t tVar = jVar.f310899b;
            s1Var.g(new nf3.n(tVar != null ? tVar.f310945a : "", jVar.f310901d, jVar.f310906i));
            return;
        }
        if (i16 == 2) {
            if (i17 != -1 || intent == null) {
                return;
            }
            jVar.s(intent);
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new nf3.q(jVar.i(), f144559m));
            return;
        }
        if (i16 == 3) {
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            r10 r10Var = walletPayResultEvent.f52306g;
            r10Var.f213971c = i16;
            r10Var.f213969a = intent;
            this.f144565i.callback(walletPayResultEvent);
            return;
        }
        if (i16 == 4) {
            v vVar2 = this.f144564h;
            if (vVar2 != null) {
                vVar2.a(0, 0, "");
                return;
            }
            return;
        }
        if (i16 != 10000) {
            return;
        }
        this.f144560d.showDialog(-10002);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new nf3.p(jVar.f310901d, jVar.f310909l));
    }

    public void c() {
        rg0.j1.i();
        rg0.j1.n().f345592b.a(553, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(554, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(q51.s1.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(556, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.lab.d.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(578, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(i2.CTRL_INDEX, this);
    }

    public void d() {
        rg0.j1.i();
        rg0.j1.n().f345592b.s(553, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(554, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(q51.s1.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(556, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.lab.d.CTRL_INDEX, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(578, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(i2.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        Activity activity = this.f144560d;
        nf3.j jVar = this.f144563g;
        if (i16 != 0 || i17 != 0) {
            if (i17 == -10010003) {
                m2.j("MicroMsg.MallProductUI", "deal with MMBIZPAY_FUNC_ERR_NO_EXISTED_PRODUCT", null);
                if (n1Var instanceof nf3.o) {
                    nf3.o oVar = (nf3.o) n1Var;
                    jVar.u(oVar.f310929g, oVar.f310930h);
                    v vVar = this.f144564h;
                    if (vVar != null) {
                        vVar.a(i16, i17, str);
                        return;
                    }
                    return;
                }
                return;
            }
            m2.j("MicroMsg.MallProductUI", "unkown errCode " + i17, null);
            if (x8.K0(str)) {
                str2 = i17 + " : " + activity.getString(R.string.gro);
            } else {
                str2 = str;
            }
            v vVar2 = this.f144564h;
            if (vVar2 != null) {
                vVar2.a(i16, i17, str2);
                return;
            }
            return;
        }
        if (n1Var instanceof nf3.o) {
            nf3.o oVar2 = (nf3.o) n1Var;
            jVar.u(oVar2.f310929g, oVar2.f310930h);
            v vVar3 = this.f144564h;
            if (vVar3 != null) {
                vVar3.a(i16, i17, str);
            }
            if (x8.K0(oVar2.f310929g.f310945a)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11007, jVar.j(), oVar2.f310928f, Integer.valueOf(f144559m), 1);
                return;
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11007, jVar.j(), oVar2.f310929g.f310945a, Integer.valueOf(f144559m), 1);
                return;
            }
        }
        if (n1Var instanceof nf3.q) {
            nf3.q qVar = (nf3.q) n1Var;
            String str3 = qVar.f310937f;
            LinkedList linkedList = qVar.f310938g;
            LinkedList linkedList2 = qVar.f310939h;
            jVar.f310901d = str3;
            jVar.f310914q = linkedList2;
            jVar.f310913p = linkedList;
            jVar.t(0);
            Activity activity2 = this.f144560d;
            Intent intent = new Intent(activity, (Class<?>) MallProductSubmitUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/plugin/product/ui/MallProductHelper", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity2, "com/tencent/mm/plugin/product/ui/MallProductHelper", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11009, jVar.j(), jVar.f310899b.f310945a, Integer.valueOf(f144559m), 1);
            return;
        }
        if (n1Var instanceof nf3.m) {
            return;
        }
        if (n1Var instanceof nf3.s) {
            String str4 = ((nf3.s) n1Var).f310944f;
            int i18 = f144559m == 7 ? 1001 : 6;
            of3.n nVar = jVar.f310899b.f310950f;
            String str5 = nVar != null ? nVar.f319359d : null;
            if (!x8.K0(str4)) {
                PayInfo payInfo = new PayInfo();
                payInfo.f181654m = str4;
                payInfo.f181656o = str5;
                payInfo.f181657p = null;
                payInfo.f181649e = i18;
                payInfo.f181661t = null;
                payInfo.f181651g = 0;
                mq4.z.e(activity, payInfo, 3);
            }
            this.f144565i.alive();
            return;
        }
        if (n1Var instanceof nf3.r) {
            tw4.e1.S(activity, activity.getString(R.string.gs6));
            a();
            return;
        }
        if (n1Var instanceof nf3.n) {
            try {
                activity.dismissDialog(-10002);
            } catch (Exception e16) {
                m2.e("MicroMsg.MallProductUI", e16.toString(), null);
            }
            jVar.f310913p = ((nf3.n) n1Var).f310925f;
            jVar.t(0);
            return;
        }
        if (n1Var instanceof nf3.p) {
            try {
                activity.dismissDialog(-10002);
            } catch (Exception e17) {
                m2.e("MicroMsg.MallProductUI", e17.toString(), null);
            }
            nf3.p pVar = (nf3.p) n1Var;
            String str6 = pVar.f310934g;
            LinkedList linkedList3 = pVar.f310933f;
            jVar.getClass();
            if (!x8.K0(str6) && linkedList3 != null && linkedList3.size() > 0) {
                if (jVar.f310917t == null) {
                    jVar.f310917t = new HashMap();
                }
                ((HashMap) jVar.f310917t).put(str6, linkedList3);
            }
            v vVar4 = this.f144564h;
            if (vVar4 != null) {
                vVar4.a(i16, i17, str);
            }
        }
    }
}
