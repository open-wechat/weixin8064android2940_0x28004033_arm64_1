package uf4;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.wallet_core.ui.r1;
import gl.sb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import lt4.d0;
import lt4.g0;
import lt4.h0;
import lt4.i0;
import oh5.f0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f372648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f372649e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f372649e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f372649e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c1 c1VarA;
        ArrayList arrayList;
        long createTime;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f372648d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = sb.f252515p;
            lt4.a aVar2 = sb.f252516q;
            g0 g0VarA = i0Var.h(aVar2.h()).a();
            d0 d0VarH = i0Var.h(aVar2.h());
            lt4.a aVar3 = sb.f252517r;
            d0VarH.f300465d = aVar3.j(this.f372649e.f372674a);
            g0 g0VarA2 = d0VarH.a();
            of4.a aVar4 = of4.b.f319364m;
            int iM = g0VarA.m(aVar4.a());
            m2.j("MicroMsg.WalletLedgerDataCenter", "start initTable for talker:" + this.f372649e.f372674a + " count:" + g0VarA2.m(aVar4.a()) + " all count:" + iM, null);
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            linkedList.add(aVar2);
            lt4.a aVar5 = sb.f252518s;
            linkedList.add(aVar5);
            h0 h0VarJ = aVar3.j(this.f372649e.f372674a);
            linkedList2.add(aVar5.v());
            d0 d0VarG = i0Var.g(linkedList);
            d0VarG.f300465d = h0VarJ;
            d0VarG.f300467f = linkedList2;
            d0VarG.f300468g = linkedList3;
            d0VarG.c(1, 0);
            sb sbVar = (sb) d0VarG.a().o(aVar4.a(), sb.class);
            if (sbVar == null) {
                this.f372649e.s(4);
                p.a(this.f372649e, 0L, true);
            } else if (sbVar.E0() > 0) {
                p.a(this.f372649e, sbVar.E0(), true);
            }
            LinkedList linkedList4 = new LinkedList();
            LinkedList linkedList5 = new LinkedList();
            LinkedList linkedList6 = new LinkedList();
            linkedList4.add(aVar2);
            linkedList4.add(aVar5);
            h0 h0VarJ2 = aVar3.j(this.f372649e.f372674a);
            linkedList5.add(aVar5.u());
            d0 d0VarG2 = i0Var.g(linkedList4);
            d0VarG2.f300465d = h0VarJ2;
            d0VarG2.f300467f = linkedList5;
            d0VarG2.f300468g = linkedList6;
            d0VarG2.c(1, 0);
            sb sbVar2 = (sb) d0VarG2.a().o(aVar4.a(), sb.class);
            if (sbVar2 != null) {
                p.a(this.f372649e, sbVar2.E0(), false);
            }
            p pVar = this.f372649e;
            pVar.getClass();
            int size = 0;
            do {
                i0 i0Var2 = sb.f252515p;
                LinkedList linkedList7 = new LinkedList();
                LinkedList linkedList8 = new LinkedList();
                LinkedList linkedList9 = new LinkedList();
                linkedList7.add(sb.f252516q);
                linkedList7.add(sb.f252524y);
                linkedList7.add(sb.f252520u);
                linkedList7.add(sb.f252521v);
                linkedList7.add(sb.f252518s);
                lt4.a aVar6 = sb.f252517r;
                linkedList7.add(aVar6);
                lt4.u uVar = (lt4.u) aVar6.j(pVar.f372674a).d(sb.f252522w.i(301));
                uVar.f(sb.f252523x.w(0L));
                d0 d0VarG3 = sb.f252515p.g(linkedList7);
                d0VarG3.f300465d = uVar;
                d0VarG3.d(linkedList8);
                d0VarG3.b(linkedList9);
                d0VarG3.c(100, size);
                g0 g0VarA3 = d0VarG3.a();
                synchronized (ug0.k.f372755i) {
                    j1.b().c();
                    if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                        throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                    }
                    c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
                }
                List listK = g0VarA3.k(((of4.b) c1VarA).L2(), sb.class);
                StringBuilder sb6 = new StringBuilder("queryRemittanceOrder for talker:");
                sb6.append(pVar.f372674a);
                sb6.append(" offset:");
                sb6.append(size);
                sb6.append(" remittanceRecord:");
                arrayList = (ArrayList) listK;
                sb6.append(arrayList.size());
                m2.j("MicroMsg.WalletLedgerDataCenter", sb6.toString(), null);
                if (arrayList.isEmpty()) {
                    break;
                }
                size += arrayList.size();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    sb sbVar3 = (sb) it.next();
                    i8 i8VarN = sn0.g0.U0.n(sbVar3.F0(), sbVar3.D0());
                    if (i8VarN == null) {
                        pVar.r(sbVar3);
                    } else {
                        String strX1 = i8VarN.X1();
                        rn0.q qVarU = rn0.q.u(strX1);
                        if (strX1 == null || qVarU == null) {
                            m2.e("MicroMsg.WalletLedgerDataCenter", "queryRemittanceOrder msgId:" + i8VarN.getMsgId() + " xml or content is null!", null);
                            pVar.r(sbVar3);
                        } else {
                            yk3.c cVarG0 = rk3.p.da().ma().G0(qVarU.K0);
                            int i17 = cVarG0 != null ? cVarG0.field_receiveStatus : -1;
                            if (i17 <= 0) {
                                i17 = qVarU.H0;
                            }
                            if (i17 == 3 || i17 == 5 || i17 == 8) {
                                String payFeeDesc = qVarU.I0;
                                kotlin.jvm.internal.o.f(payFeeDesc, "payFeeDesc");
                                sbVar3.V0(pVar.h(payFeeDesc));
                                if (cVarG0 != null) {
                                    createTime = cVarG0.field_receiveTime;
                                    if (createTime <= 0) {
                                    }
                                    sbVar3.R0(createTime);
                                    sbVar3.P0(r1.t(sbVar3.E0()));
                                    pVar.q(sbVar3, false);
                                }
                                createTime = i8VarN.getCreateTime();
                                sbVar3.R0(createTime);
                                sbVar3.P0(r1.t(sbVar3.E0()));
                                pVar.q(sbVar3, false);
                            }
                        }
                    }
                }
            } while (arrayList.size() >= 100);
            p pVar2 = this.f372649e;
            this.f372648d = 1;
            if (p.c(pVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p.d(this.f372649e);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        p pVar3 = this.f372649e;
        this.f372648d = 2;
        if (p.b(pVar3, this) == aVar) {
            return aVar;
        }
        p.d(this.f372649e);
        return f0.f319900a;
    }
}
