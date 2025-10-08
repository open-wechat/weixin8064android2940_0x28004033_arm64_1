package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.net.URLDecoder;
import java.util.LinkedList;
import pb0.a3;
import wq4.fn;
import wq4.gn;
import wq4.mm0;

/* loaded from: classes10.dex */
public class q extends com.tencent.mm.wallet_core.model.d1 implements com.tencent.mm.wallet_core.model.t {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147647d;

    /* renamed from: e, reason: collision with root package name */
    public gn f147648e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147649f;

    /* renamed from: g, reason: collision with root package name */
    public final String f147650g;

    /* renamed from: h, reason: collision with root package name */
    public F2fDynamicStartPayEvent f147651h = null;

    /* renamed from: i, reason: collision with root package name */
    public final int f147652i;

    public q(p pVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new fn();
        lVar.f66575b = new gn();
        lVar.f66577d = 1633;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fplaceorder";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        i14.v vVarA = i14.u.a();
        String str = pVar.f147631p;
        this.f147650g = str;
        this.f147652i = pVar.f147621f;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147647d = oVarA;
        fn fnVar = (fn) oVarA.f66620a.f66594a;
        fnVar.f399197d = pVar.f147616a;
        fnVar.f399198e = URLDecoder.decode(pVar.f147617b);
        fnVar.f399199f = pVar.f147618c;
        fnVar.f399200g = pVar.f147619d;
        fnVar.f399201h = pVar.f147620e;
        fnVar.f399202i = pVar.f147621f;
        fnVar.M = pVar.f147641z;
        fnVar.f399203m = pVar.f147622g;
        fnVar.f399205o = pVar.f147623h;
        fnVar.f399204n = pVar.f147624i;
        fnVar.f399208r = pVar.f147625j;
        fnVar.F = pVar.f147635t;
        fnVar.H = pVar.f147637v;
        fnVar.f399209s = pVar.f147627l;
        fnVar.I = pVar.f147638w;
        mm0 mm0Var = pVar.f147628m;
        if (mm0Var != null) {
            fnVar.f399210t = mm0Var;
        }
        fnVar.f399211u = pVar.f147629n;
        fnVar.f399212v = pVar.f147630o;
        if (pVar.f147626k == 1) {
            fnVar.f399206p = com.tencent.mm.sdk.platformtools.v0.f182545a.f(false);
            fnVar.f399207q = 0;
        }
        fnVar.f399215y = vVarA.f266270a;
        fnVar.f399216z = vVarA.f266271b;
        fnVar.f399214x = ((a3) bv4.n0.c(a3.class)).Ma().v();
        fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
        fnVar.f399213w = aVar != null ? aVar.isRoot() : false;
        fnVar.A = str;
        fnVar.B = pVar.f147632q;
        fnVar.C = pVar.f147633r;
        fnVar.G = pVar.f147636u;
        fnVar.D = pVar.f147634s;
        LinkedList linkedList = pVar.B;
        if (linkedList != null) {
            fnVar.L = linkedList;
            m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "extra_buy_detail_infos count: %d", Integer.valueOf(linkedList.size()));
        }
        String str2 = pVar.f147639x;
        if (str2 != null) {
            fnVar.f399196J = str2;
            m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "inputRecvName:%s", str2);
        }
        String str3 = pVar.f147640y;
        if (str3 != null) {
            fnVar.K = str3;
            m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "checkRecvNameSign:%s", str3);
        }
        fnVar.N = pVar.A;
        fnVar.P = pVar.C.booleanValue();
        fnVar.R = pVar.E;
        if (pVar.C.booleanValue()) {
            fnVar.Q = pVar.D.booleanValue();
        }
        m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "NetSceneBusiF2fPlaceOrder dycodeurl: %s", pVar.f147631p);
        m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "NetSceneBusiF2fPlaceOrder, scene: %s, channel: %s, total: %s, origin: %s, qrcode: %s, getPayWifi: %s favor_compose_info %s dynamicCodeUrl %s cancel_f2fid:%s cancel_reason:%s unpayType:%s amount_remind_sign:%s,qrcodeSenderName\uff1a%s", Integer.valueOf(pVar.f147618c), Integer.valueOf(pVar.f147622g), Integer.valueOf(pVar.f147621f), Integer.valueOf(pVar.f147641z), pVar.f147617b, Integer.valueOf(pVar.f147626k), a.c(pVar.f147628m), str, pVar.f147635t, Integer.valueOf(pVar.f147637v), Integer.valueOf(pVar.f147636u), pVar.f147638w, pVar.E);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147649f = u0Var;
        return dispatch(sVar, this.f147647d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1633;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f147648e = (gn) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.format("trans_id: %s,", this.f147648e.f400079q));
        stringBuffer.append(String.format("zero_pay_flag: %s,", Integer.valueOf(this.f147648e.f400081s)));
        stringBuffer.append(String.format("can_use_fingerprint: %s,", Integer.valueOf(this.f147648e.f400087y)));
        stringBuffer.append(String.format("payer_need_auth_flag: %s,", Integer.valueOf(this.f147648e.f400082t)));
        com.tencent.mm.wallet_core.model.o oVar = new com.tencent.mm.wallet_core.model.o(i17, i18, str);
        com.tencent.mm.wallet_core.model.z0.getRetModel(i17, i18, str, oVar);
        Integer numValueOf = Integer.valueOf(this.f147648e.f400069d);
        gn gnVar = this.f147648e;
        String str2 = gnVar.f400070e;
        String str3 = gnVar.f400079q;
        String str4 = gnVar.f400074i;
        Integer numValueOf2 = Integer.valueOf(gnVar.f400078p);
        gn gnVar2 = this.f147648e;
        m2.j("MicroMsg.NetSceneBusiF2fPlaceOrder", "ret_code: %s, ret_msg: %s trans_id: %s f2f_id: %s re_getfavor: %s payok_checksign: %s reqKey %s ret:%s", numValueOf, str2, str3, str4, numValueOf2, gnVar2.f400075m, gnVar2.f400071f, stringBuffer.toString());
        com.tencent.mm.modelbase.u0 u0Var = this.f147649f;
        if (u0Var != null) {
            u0Var.onSceneEnd(oVar.f200595a, oVar.f200596b, oVar.f200597c, this);
        }
    }
}
