package uf4;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import gl.sb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import lt4.g0;
import nt0.w1;
import rg0.j1;
import wq4.h85;
import wq4.k85;
import wq4.se;
import wq4.sq4;
import wq4.vm5;

/* loaded from: classes10.dex */
public final class o implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f372671a;

    public o(p pVar) {
        this.f372671a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        c1 c1VarA;
        c1 c1VarA2;
        sq4 sq4Var;
        Iterator it;
        boolean z16;
        c1 c1VarA3;
        LinkedList linkedList;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ((ArrayList) this.f372671a.f372676c).remove(Integer.valueOf(fVar.f66525f.hashCode()));
        m2.j("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder errCode:%s errMsg:%s errType:%s orders:%d", Integer.valueOf(fVar.f66521b), fVar.f66522c, Integer.valueOf(fVar.f66520a), Integer.valueOf(((se) fVar.f66523d).f409824d.size()));
        Object[] objArr = null;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            LinkedList<sq4> orders = ((se) fVar.f66523d).f409824d;
            kotlin.jvm.internal.o.f(orders, "orders");
            p pVar = this.f372671a;
            for (sq4 sq4Var2 : orders) {
                int i16 = sq4Var2.f410107d;
                long j16 = 0;
                if (i16 == 1) {
                    vm5 vm5Var = sq4Var2.f410108e;
                    if (vm5Var == null || x8.K0(vm5Var.f412654d)) {
                        m2.s("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder order.sendOrder is empty", null);
                    } else {
                        g0 g0VarO0 = sb.O0(sq4Var2.f410108e.f412654d);
                        synchronized (ug0.k.f372755i) {
                            j1.b().c();
                            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                            }
                            c1VarA2 = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
                        }
                        sb sbVar = (sb) g0VarO0.o(((of4.b) c1VarA2).L2(), sb.class);
                        if (sbVar == null) {
                            m2.s("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder sendOrder:" + sq4Var2.f410108e.f412654d + " record is empty", objArr);
                        } else {
                            vm5 vm5Var2 = sq4Var2.f410108e;
                            int i17 = vm5Var2.f412656f;
                            if (i17 == 0 || (i17 == 2 && ((linkedList = vm5Var2.f412657g) == null || linkedList.isEmpty()))) {
                                pVar.r(sbVar);
                            } else {
                                LinkedList receivers = sq4Var2.f410108e.f412657g;
                                kotlin.jvm.internal.o.f(receivers, "receivers");
                                Iterator it5 = receivers.iterator();
                                while (it5.hasNext()) {
                                    k85 k85Var = (k85) it5.next();
                                    m2.j("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder sendOrder, sendId:" + sq4Var2.f410108e.f412654d + " user:" + k85Var.f402976d + " time:" + sbVar.E0() + " msgid:" + sbVar.D0() + " amount:" + k85Var.f402977e, objArr);
                                    if (x8.K0(k85Var.f402976d) || k85Var.f402977e <= j16) {
                                        sq4Var = sq4Var2;
                                    } else {
                                        String str = sq4Var2.f410108e.f412654d + '_' + k85Var.f402976d;
                                        g0 g0VarO02 = sb.O0(str);
                                        synchronized (ug0.k.f372755i) {
                                            j1.b().c();
                                            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                                                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                                            }
                                            c1VarA3 = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
                                        }
                                        sb sbVar2 = (sb) g0VarO02.o(((of4.b) c1VarA3).L2(), sb.class);
                                        if (sbVar2 != null) {
                                            sq4Var = sq4Var2;
                                            if (sbVar2.G0() == k85Var.f402977e) {
                                            }
                                            z16 = true;
                                            it5 = it;
                                            sq4Var2 = sq4Var;
                                            objArr = null;
                                            j16 = 0;
                                        } else {
                                            sq4Var = sq4Var2;
                                        }
                                        sb sbVar3 = new sb();
                                        sbVar3.c1(str);
                                        sbVar3.S0(pVar.f372674a);
                                        it = it5;
                                        sbVar3.R0(k85Var.f402978f * 1000);
                                        sbVar3.P0(r1.t(k85Var.f402978f));
                                        sbVar3.Q0(sbVar.D0());
                                        sbVar3.Z0(k85Var.f402976d);
                                        sbVar3.Y0(sbVar.J0());
                                        sbVar3.V0(k85Var.f402977e);
                                        sbVar3.W0(2);
                                        pVar.q(sbVar3, sbVar2 == null);
                                        if (k85Var.f402976d.equals(w1.s())) {
                                            sb sbVar4 = new sb();
                                            sbVar4.c1(sq4Var.f410108e.f412654d + "_my_" + k85Var.f402976d);
                                            sbVar4.S0(pVar.f372674a);
                                            sbVar4.R0(sbVar3.E0());
                                            sbVar4.P0(sbVar3.y0());
                                            sbVar4.Q0(sbVar.D0());
                                            sbVar4.Z0(k85Var.f402976d);
                                            sbVar4.Y0(sbVar.J0());
                                            sbVar4.V0(k85Var.f402977e);
                                            z16 = true;
                                            sbVar4.W0(1);
                                            pVar.q(sbVar4, sbVar2 == null);
                                        } else {
                                            z16 = true;
                                        }
                                        it5 = it;
                                        sq4Var2 = sq4Var;
                                        objArr = null;
                                        j16 = 0;
                                    }
                                    it = it5;
                                    z16 = true;
                                    it5 = it;
                                    sq4Var2 = sq4Var;
                                    objArr = null;
                                    j16 = 0;
                                }
                                if (sq4Var2.f410108e.f412656f == 2) {
                                    pVar.r(sbVar);
                                }
                            }
                        }
                    }
                } else if (i16 != 2) {
                    continue;
                } else {
                    h85 h85Var = sq4Var2.f410109f;
                    if (h85Var == null || x8.K0(h85Var.f400613d)) {
                        m2.s("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder order.receiveOrder is empty", null);
                    } else {
                        g0 g0VarO03 = sb.O0(sq4Var2.f410109f.f400613d);
                        synchronized (ug0.k.f372755i) {
                            j1.b().c();
                            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                            }
                            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
                        }
                        sb sbVar5 = (sb) g0VarO03.o(((of4.b) c1VarA).L2(), sb.class);
                        if (sbVar5 == null) {
                            m2.s("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder receiveOrder:" + sq4Var2.f410109f.f400613d + " record is empty", null);
                        } else {
                            h85 h85Var2 = sq4Var2.f410109f;
                            int i18 = h85Var2.f400618i;
                            if (i18 == 0 || (i18 == 2 && h85Var2.f400616g <= 0)) {
                                pVar.r(sbVar5);
                            } else {
                                m2.j("MicroMsg.WalletLedgerDataCenter", "queryHongBaoOrder receiverOrder, sendId:" + sbVar5.L0() + " user:" + sbVar5.K0() + " time:" + sq4Var2.f410109f.f400617h + " msgid:" + sbVar5.D0() + " amount:" + sq4Var2.f410109f.f400616g, null);
                                sbVar5.V0(sq4Var2.f410109f.f400616g);
                                sbVar5.R0(sq4Var2.f410109f.f400617h * ((long) 1000));
                                sbVar5.P0(r1.t(sq4Var2.f410109f.f400617h));
                                pVar.q(sbVar5, false);
                            }
                        }
                    }
                }
                objArr = null;
            }
        }
        p.d(this.f372671a);
        ((kotlinx.coroutines.sync.o) this.f372671a.f372677d).b();
        return null;
    }
}
