package w95;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;
import pb0.a3;
import rg0.j1;

/* loaded from: classes10.dex */
public class a implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.wallet_core.tenpay.model.p f389987d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.wallet_core.tenpay.model.i f389988e;

    /* renamed from: f, reason: collision with root package name */
    public int f389989f = 0;

    /* renamed from: g, reason: collision with root package name */
    public u0 f389990g;

    public a(u0 u0Var) {
        this.f389990g = u0Var;
    }

    public final void a(com.tencent.mm.wallet_core.tenpay.model.p pVar) {
        com.tencent.mm.wallet_core.tenpay.model.i dVar;
        this.f389987d = pVar;
        pVar.setHasRetried(true);
        j1.i();
        j1.n().f345592b.a(385, this);
        int i16 = ((a3) n0.c(a3.class)).Ma().f345180r;
        if (i16 <= 0) {
            i16 = 10000;
        }
        this.f389989f++;
        HashMap map = (HashMap) this.f389987d.f200692d;
        String str = (String) map.get("req_key");
        if (x8.K0(str)) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "no reqKey", null);
            dVar = new com.tencent.mm.wallet_core.tenpay.model.i(map);
        } else {
            m2.j("MicroMsg.DelayQueryOrderHelper", "payorder reqKey: %s", str);
            m2.j("MicroMsg.DelayQueryOrderHelper", "delayquery go new split cgi", null);
            dVar = str.startsWith("sns_aa_") ? new com.tencent.mm.wallet_core.tenpay.model.d(map) : str.startsWith("sns_tf_") ? new com.tencent.mm.wallet_core.tenpay.model.m(map) : str.startsWith("sns_ff_") ? new com.tencent.mm.wallet_core.tenpay.model.f(map) : str.startsWith("ts_") ? new com.tencent.mm.wallet_core.tenpay.model.g(map) : str.startsWith("sns_") ? new com.tencent.mm.wallet_core.tenpay.model.k(map) : str.startsWith("offline_") ? new com.tencent.mm.wallet_core.tenpay.model.h(map) : str.startsWith("up_") ? new com.tencent.mm.wallet_core.tenpay.model.n(map) : str.startsWith("seb_ff_") ? new com.tencent.mm.wallet_core.tenpay.model.j(map) : str.startsWith("tax_") ? new com.tencent.mm.wallet_core.tenpay.model.l(map) : str.startsWith("dc_") ? new com.tencent.mm.wallet_core.tenpay.model.e(map) : new com.tencent.mm.wallet_core.tenpay.model.i(map);
        }
        this.f389988e = dVar;
        int i17 = ((a3) n0.c(a3.class)).Ma().f345181s;
        com.tencent.mm.wallet_core.tenpay.model.i iVar = this.f389988e;
        int i18 = this.f389989f;
        int i19 = i18 < i17 ? 0 : 1;
        iVar.getClass();
        HashMap map2 = new HashMap();
        map2.put("is_last_query", i19 + "");
        map2.put("curr_query_count", i18 + "");
        iVar.addRequestData(map2);
        m2.j("MicroMsg.DelayQueryOrderHelper", "doLoopDelayScene,delay = %s queryOrderCount %s", Integer.valueOf(i16), Integer.valueOf(i17));
        j1.i();
        j1.n().f345592b.h(this.f389988e, i16);
    }

    public void b(int i16, int i17, String str, JSONObject jSONObject, com.tencent.mm.wallet_core.tenpay.model.i iVar) {
        m2.j("MicroMsg.DelayQueryOrderHelper", "doRealCallback errCode = " + i17 + "errType = " + i16, null);
        if (this.f389987d != null && jSONObject != null && i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "doRealCallback mScene !=null", null);
            this.f389987d.onGYNetEnd(i17, str, jSONObject);
            this.f389990g.onSceneEnd(i16, i17, str, this.f389987d);
            int i18 = this.f389989f;
            if (i18 == 1) {
                g0.INSTANCE.B(965L, 4L, 1L);
            } else if (i18 == 2) {
                g0.INSTANCE.B(965L, 5L, 1L);
            } else if (i18 == 3) {
                g0.INSTANCE.B(965L, 6L, 1L);
            }
        } else if (this.f389990g != null) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "doRealCallback mRealCallback !=null", null);
            this.f389990g.onSceneEnd(i16, i17, str, this.f389987d);
            int i19 = this.f389989f;
            if (i19 == 1) {
                g0.INSTANCE.B(965L, 7L, 1L);
            } else if (i19 == 2) {
                g0.INSTANCE.B(965L, 8L, 1L);
            } else if (i19 == 3) {
                g0.INSTANCE.B(965L, 9L, 1L);
            }
            if (!iVar.checkRecSrvResp()) {
                int i26 = this.f389989f;
                if (i26 == 1) {
                    g0.INSTANCE.B(965L, 15L, 1L);
                } else if (i26 == 2) {
                    g0.INSTANCE.B(965L, 16L, 1L);
                } else if (i26 == 3) {
                    g0.INSTANCE.B(965L, 17L, 1L);
                }
            }
        }
        m2.j("MicroMsg.DelayQueryOrderHelper", "doRealCallback reset", null);
        this.f389989f = 0;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.i) || !this.f389988e.equals(n1Var)) {
            if ((n1Var instanceof com.tencent.mm.wallet_core.tenpay.model.p) && this.f389987d.equals(n1Var)) {
                j1.i();
                j1.n().f345592b.s(385, this);
                com.tencent.mm.wallet_core.tenpay.model.p pVar = (com.tencent.mm.wallet_core.tenpay.model.p) n1Var;
                if (pVar.ishasCGiRetried()) {
                    if (this.f389987d.checkPaySuccess()) {
                        m2.j("MicroMsg.DelayQueryOrderHelper", "PaySuccess ok", null);
                        b(i16, i17, str, pVar.f200698m, this.f389988e);
                        return;
                    }
                    if (this.f389987d.f200693e == 1) {
                        m2.j("MicroMsg.DelayQueryOrderHelper", "try isServerDelayQuery true", null);
                        a(this.f389987d);
                        return;
                    } else {
                        String str2 = ((a3) n0.c(a3.class)).Ma().f345182t;
                        m2.j("MicroMsg.DelayQueryOrderHelper", "PaySuccess error %s", str2);
                        b(i16, i17, str2, pVar.f200698m, this.f389988e);
                        return;
                    }
                }
                return;
            }
            return;
        }
        j1.i();
        j1.n().f345592b.s(385, this);
        com.tencent.mm.wallet_core.tenpay.model.i iVar = (com.tencent.mm.wallet_core.tenpay.model.i) n1Var;
        if (iVar.f200691e == 1) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "handlerLoopQueryOrder step A", null);
            b(i16, i17, str, iVar.f200690d, iVar);
            return;
        }
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "handlerLoopQueryOrder step B", null);
            if (iVar.f200691e != 2) {
                b(i16, i17, str, iVar.f200690d, iVar);
                return;
            } else {
                com.tencent.mm.wallet_core.tenpay.model.p pVar2 = this.f389987d;
                b(pVar2.f200695g, pVar2.f200696h, pVar2.f200697i, pVar2.f200698m, iVar);
                return;
            }
        }
        if (!iVar.checkRecSrvResp() && this.f389989f < ((a3) n0.c(a3.class)).Ma().f345181s) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "handlerLoopQueryOrder step C", null);
            m2.j("MicroMsg.DelayQueryOrderHelper", "PaySuccess error %s", ((a3) n0.c(a3.class)).Ma().f345182t);
            g0.INSTANCE.B(965L, 0L, 1L);
            a(this.f389987d);
            return;
        }
        com.tencent.mm.wallet_core.tenpay.model.p pVar3 = this.f389987d;
        int i18 = ((a3) n0.c(a3.class)).Ma().f345181s;
        m2.j("MicroMsg.DelayQueryOrderHelper", " isServerDelayQuery %s mDelayQueryTime %s ", Boolean.valueOf(pVar3.f200693e == 1), Integer.valueOf(this.f389989f));
        if (this.f389989f < i18) {
            m2.j("MicroMsg.DelayQueryOrderHelper", "handlerLoopQueryOrder step D doLoopDelayScene", null);
            a(this.f389987d);
            return;
        }
        m2.j("MicroMsg.DelayQueryOrderHelper", "handlerLoopQueryOrder step D fail, retmsg_type: %s", Integer.valueOf(iVar.f200691e));
        int i19 = iVar.f200691e;
        if (i19 == 1) {
            b(i16, i17, str, iVar.f200690d, iVar);
            return;
        }
        if (i19 == 2) {
            com.tencent.mm.wallet_core.tenpay.model.p pVar4 = this.f389987d;
            b(pVar4.f200695g, pVar4.f200696h, pVar4.f200697i, pVar4.f200698m, iVar);
            return;
        }
        String str3 = ((a3) n0.c(a3.class)).Ma().f345182t;
        if (!x8.K0(this.f389987d.f200697i)) {
            str3 = this.f389987d.f200697i;
        }
        String str4 = str3;
        m2.j("MicroMsg.DelayQueryOrderHelper", "PaySuccess error %s", str4);
        com.tencent.mm.wallet_core.tenpay.model.p pVar5 = this.f389987d;
        b(pVar5.f200695g, pVar5.f200696h, str4, pVar5.f200698m, iVar);
    }
}
