package rf4;

import android.text.TextUtils;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.k10;
import dl.l10;
import java.util.ArrayList;
import pb0.a3;

/* loaded from: classes10.dex */
public class g1 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public WalletGetUserInfoEvent f345031d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f345032e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f345033f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f345034g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.n1 f345035h;

    public g1() {
        super(0);
        this.f345032e = false;
        this.f345033f = false;
        this.f345034g = false;
    }

    public final void b(WalletGetUserInfoEvent walletGetUserInfoEvent) {
        if (nt0.w1.J()) {
            this.f345035h = new lf4.a();
            rg0.j1.d().g(this.f345035h);
            return;
        }
        int i16 = walletGetUserInfoEvent.f52299g.f213374a;
        boolean z16 = true;
        if (i16 != 0 && i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 6 && i16 != 8 && i16 != 9 && i16 != 10 && i16 != 11 && i16 != 12 && i16 != 13 && i16 != 14 && i16 != 15 && i16 != 16 && i16 != 17 && i16 != 18 && i16 != 19 && i16 != 20 && i16 != 21 && i16 != 22 && i16 != 23) {
            z16 = false;
        }
        if (!z16) {
            i16 = 0;
        }
        this.f345035h = new jf4.e0(null, i16);
        rg0.j1.d().g(this.f345035h);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WalletGetUserInfoEvent walletGetUserInfoEvent = (WalletGetUserInfoEvent) iEvent;
        if (!(walletGetUserInfoEvent instanceof WalletGetUserInfoEvent)) {
            m2.f("MicroMsg.WalletGetUserInfoEventListener", "mismatched event", null);
            return false;
        }
        this.f345032e = false;
        this.f345031d = walletGetUserInfoEvent;
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        this.f345033f = k10Var.f213375b;
        boolean z16 = k10Var.f213376c;
        this.f345034g = z16;
        m2.j("MicroMsg.WalletGetUserInfoEventListener", "mustNotifyAfterNetEnd: %s", Boolean.valueOf(z16));
        rg0.j1.i();
        rg0.j1.n().f345592b.a(385, this);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1518, this);
        if (((a3) bv4.n0.c(a3.class)).Ma().s()) {
            m2.j("MicroMsg.WalletGetUserInfoEventListener", "data is invalid. doScene", null);
            b(walletGetUserInfoEvent);
        } else if (walletGetUserInfoEvent.f52299g.f213375b) {
            m2.j("MicroMsg.WalletGetUserInfoEventListener", "use cache", null);
            x1 x1VarMa = ((a3) bv4.n0.c(a3.class)).Ma();
            x1VarMa.getClass();
            long jI1 = x8.i1();
            m2.j("MicroMsg.WalletUserInfoManger", "checkCacheTimeout, nowSecs: %s, cacheDeadTime: %s", Long.valueOf(jI1), Long.valueOf(x1VarMa.f345178p));
            long j16 = x1VarMa.f345178p;
            if (j16 <= 0 || jI1 > j16) {
                m2.j("MicroMsg.WalletGetUserInfoEventListener", "cache timeout, do NetSceneTenpayQueryBoundBankcard", null);
                b(walletGetUserInfoEvent);
            } else {
                if (!this.f345034g) {
                    this.f345032e = true;
                }
                m2.j("MicroMsg.WalletGetUserInfoEventListener", "cache data is ok. doCallback", null);
                f(0, "", null, false);
                b(walletGetUserInfoEvent);
            }
        } else {
            x1 x1VarMa2 = ((a3) bv4.n0.c(a3.class)).Ma();
            long jH1 = x8.H1(x1VarMa2.f345177o);
            m2.j("MicroMsg.WalletUserInfoManger", "dead time : %d, nowSec: %d, pass time " + jH1, Long.valueOf(x1VarMa2.f345177o), Long.valueOf(System.currentTimeMillis() / 1000));
            if (jH1 > 0) {
                m2.j("MicroMsg.WalletGetUserInfoEventListener", "data is checkTimeOut, do NetSceneTenpayQueryBoundBankcard", null);
                b(walletGetUserInfoEvent);
            } else {
                this.f345032e = true;
                m2.j("MicroMsg.WalletGetUserInfoEventListener", "data is ok. doCallback", null);
                f(0, "", null, false);
            }
        }
        return true;
    }

    public final void f(int i16, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        ArrayList arrayList;
        String[] strArrSplit;
        Bankcard bankcard;
        ArrayList arrayList2;
        WalletGetUserInfoEvent walletGetUserInfoEvent = this.f345031d;
        if (walletGetUserInfoEvent != null) {
            l10 l10Var = walletGetUserInfoEvent.f52300h;
            l10Var.f213461d = i16;
            l10Var.f213478u = n1Var;
            l10Var.f213459b = ((a3) bv4.n0.c(a3.class)).Ma().w();
            l10 l10Var2 = this.f345031d.f52300h;
            x1 x1VarMa = ((a3) bv4.n0.c(a3.class)).Ma();
            u1 u1Var = x1VarMa.f345171i;
            l10Var2.f213460c = !((u1Var != null && u1Var.b()) || ((arrayList = x1VarMa.f345167e) != null && arrayList.size() > 0)) && ((arrayList2 = x1VarMa.f345166d) == null || arrayList2.size() <= 0);
            l10 l10Var3 = this.f345031d.f52300h;
            x1 x1VarMa2 = ((a3) bv4.n0.c(a3.class)).Ma();
            x1VarMa2.getClass();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            x1VarMa2.i(arrayList3, arrayList4);
            if (arrayList4.size() != 0) {
                rg0.j1.i();
                String str2 = (String) rg0.j1.u().d().l(196659, null);
                if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split("&")) != null && strArrSplit.length != 0) {
                    for (String str3 : strArrSplit) {
                        if (!TextUtils.isEmpty(str3)) {
                            for (int i17 = 0; i17 < arrayList4.size() && ((bankcard = (Bankcard) arrayList4.get(i17)) == null || !str3.equals(bankcard.field_bankcardType)); i17++) {
                            }
                        }
                    }
                    arrayList4.size();
                }
            }
            l10Var3.getClass();
            l10 l10Var4 = this.f345031d.f52300h;
            ((a3) bv4.n0.c(a3.class)).Ma().p().b();
            l10Var4.getClass();
            l10 l10Var5 = this.f345031d.f52300h;
            v1 v1Var = ((a3) bv4.n0.c(a3.class)).Ma().f345168f;
            l10Var5.getClass();
            l10 l10Var6 = this.f345031d.f52300h;
            ((a3) bv4.n0.c(a3.class)).Ma().q();
            l10Var6.getClass();
            this.f345031d.f52300h.f213462e = ((a3) bv4.n0.c(a3.class)).Ma().x();
            this.f345031d.f52300h.f213463f = ((a3) bv4.n0.c(a3.class)).Ma().p().e();
            this.f345031d.f52300h.f213464g = "";
            v1 v1Var2 = ((a3) bv4.n0.c(a3.class)).Ma().f345168f;
            if (n1Var != null && (n1Var instanceof jf4.e0)) {
                l10 l10Var7 = this.f345031d.f52300h;
                jf4.e0 e0Var = (jf4.e0) n1Var;
                l10Var7.f213464g = e0Var.f279664d;
                l10Var7.getClass();
                this.f345031d.f52300h.getClass();
                this.f345031d.f52300h.getClass();
                this.f345031d.f52300h.getClass();
                l10 l10Var8 = this.f345031d.f52300h;
                l10Var8.f213465h = e0Var.f279665e;
                l10Var8.f213466i = e0Var.f279666f;
                l10Var8.f213467j = e0Var.f279667g;
                l10Var8.f213468k = e0Var.f279668h;
                l10Var8.f213469l = e0Var.f279669i;
                l10Var8.f213470m = e0Var.f279670m;
                l10Var8.f213471n = e0Var.f279671n;
                l10Var8.f213472o = e0Var.f279672o;
                l10Var8.f213473p = e0Var.f279673p;
                l10Var8.getClass();
                l10 l10Var9 = this.f345031d.f52300h;
                l10Var9.f213479v = e0Var.f279681x;
                l10Var9.f213480w = e0Var.f279682y;
            }
            l10 l10Var10 = this.f345031d.f52300h;
            ((a3) bv4.n0.c(a3.class)).Ma().u();
            l10Var10.getClass();
            l10 l10Var11 = this.f345031d.f52300h;
            v1 v1Var3 = ((a3) bv4.n0.c(a3.class)).Ma().f345168f;
            l10Var11.f213474q = v1Var3 != null ? v1Var3.field_is_show_lqb : 0;
            l10 l10Var12 = this.f345031d.f52300h;
            v1 v1Var4 = ((a3) bv4.n0.c(a3.class)).Ma().f345168f;
            l10Var12.f213475r = v1Var4 != null && v1Var4.field_is_open_lqb == 1;
            l10 l10Var13 = this.f345031d.f52300h;
            v1 v1Var5 = ((a3) bv4.n0.c(a3.class)).Ma().f345168f;
            l10Var13.f213476s = v1Var5 != null ? v1Var5.field_lqb_open_url : null;
            WalletGetUserInfoEvent walletGetUserInfoEvent2 = this.f345031d;
            walletGetUserInfoEvent2.f52300h.f213477t = z16;
            Runnable runnable = walletGetUserInfoEvent2.f181874d;
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = this.f345031d.f52300h.f213458a;
            if (runnable2 != null) {
                runnable2.run();
            }
        }
        if (this.f345032e) {
            this.f345031d = null;
        }
    }

    public final void l(int i16, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        rg0.j1.d().s(385, this);
        rg0.j1.d().s(1518, this);
        if (!this.f345034g && this.f345033f && this.f345032e) {
            m2.j("MicroMsg.WalletGetUserInfoEventListener", "onSceneEnd, useCache and event end", null);
        } else {
            this.f345032e = true;
            f(i16, str, n1Var, true);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        WalletGetUserInfoEvent walletGetUserInfoEvent = this.f345031d;
        if (walletGetUserInfoEvent == null || walletGetUserInfoEvent.f52299g == null) {
            return;
        }
        m2.j("MicroMsg.WalletGetUserInfoEventListener", "onSceneEnd, errType: %s, errCode: %s, scene: %s, retry: %s", Integer.valueOf(i16), Integer.valueOf(i17), n1Var, Integer.valueOf(this.f345031d.f52299g.f213377d));
        if (n1Var != this.f345035h) {
            return;
        }
        if ((n1Var instanceof jf4.e0) || (n1Var instanceof lf4.a)) {
            if (i16 == 0 && i17 == 0) {
                l(i17, str, n1Var, true);
                return;
            }
            WalletGetUserInfoEvent walletGetUserInfoEvent2 = this.f345031d;
            k10 k10Var = walletGetUserInfoEvent2.f52299g;
            int i18 = k10Var.f213377d;
            if (i18 == 0) {
                l(i17, str, n1Var, true);
            } else {
                k10Var.f213377d = i18 - 1;
                b(walletGetUserInfoEvent2);
            }
        }
    }
}
