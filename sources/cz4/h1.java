package cz4;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import dl.w10;
import dl.y10;
import java.util.ArrayList;
import java.util.Date;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import nt0.g9;
import r53.i3;

/* loaded from: classes7.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207137d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f207138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f207139f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f207140g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(i1 i1Var, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f207139f = i1Var;
        this.f207140g = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h1 h1Var = new h1(this.f207139f, this.f207140g, continuation);
        h1Var.f207138e = obj;
        return h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rn0.q qVarU;
        String strS;
        yy4.g gVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207137d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f207138e;
            ArrayList arrayList = new ArrayList();
            Object[] objArr = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemPayUIC", "SearchJob start >> " + Thread.currentThread().getName(), null);
            i1 i1Var = this.f207139f;
            com.tencent.mm.storage.e2 e2VarG0 = d3.E4(i1Var.f207066o) ? ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(i1Var.f207066o) : null;
            long j16 = 0;
            for (i8 i8Var : this.f207140g) {
                if (!kotlinx.coroutines.y0.h(x0Var)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemPayUIC", "is no active", objArr);
                    return f0Var;
                }
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null) {
                    long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(i8Var.getCreateTime()));
                    if (j16 != jA) {
                        arrayList.add(new yy4.b(i8Var.getCreateTime()));
                    }
                    boolean zE4 = d3.E4(i1Var.f207066o);
                    String strI0 = "";
                    if (i8Var.J0() == 1) {
                        strS = nt0.w1.s();
                    } else {
                        strS = zE4 ? g9.s(i8Var.j()) : "";
                        if (x8.K0(strS)) {
                            strS = i8Var.V0();
                        }
                    }
                    d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(strS, true);
                    if (e2VarG0 != null) {
                        if (!(strS == null || strS.length() == 0)) {
                            strI0 = e2VarG0.I0(strS);
                        }
                    }
                    String str = strI0;
                    if (i1Var.M3(i8Var.getType())) {
                        yy4.g gVar2 = new yy4.g(i8Var.getCreateTime(), qVarU.f347435i, qVarU.I0, i8Var.getMsgId(), d3VarN != null ? d3VarN.h1() : objArr, d3VarN != null ? d3VarN.k2() : objArr, d3VarN != null ? d3VarN.F0() : objArr, str, i8Var.V0());
                        WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent = new WalletQueryRemittanceStatusEvent();
                        walletQueryRemittanceStatusEvent.f52312g.f214534a = qVarU.K0;
                        walletQueryRemittanceStatusEvent.e();
                        int iJ0 = i8Var.J0();
                        y10 y10Var = walletQueryRemittanceStatusEvent.f52313h;
                        boolean z16 = iJ0 == 1 ? y10Var.f214619b : !y10Var.f214619b;
                        int i17 = y10Var.f214618a;
                        boolean z17 = i17 == -2 ? false : z16;
                        if (i17 <= 0) {
                            i17 = qVarU.H0;
                        }
                        int i18 = i17;
                        gVar2.f440594f = i1Var.getActivity().getResources().getString(R.string.jjy, gVar2.f440594f);
                        gVar2.f440600l = (i18 == 1 || !(i18 == 3 || i18 == 4 || i18 == 5 || i18 == 6)) ? -352966 : -470621;
                        boolean z18 = z17;
                        gVar2.f440599k = i1.J3(i1Var, i1Var.getActivity(), i8Var, qVarU, z18, i18);
                        gVar2.f440598j = i1.K3(i1Var, i1Var.getActivity(), i8Var, qVarU, z18, i18);
                        gVar2.f440599k = i1.J3(i1Var, i1Var.getActivity(), i8Var, qVarU, z18, i18);
                        gVar2.f440599k = i1.J3(i1Var, i1Var.getActivity(), i8Var, qVarU, z18, i18);
                        gVar2.f440598j = i1.K3(i1Var, i1Var.getActivity(), i8Var, qVarU, z18, i18);
                        gVar = gVar2;
                    } else {
                        gVar = new yy4.g(i8Var.getCreateTime(), qVarU.f347435i, qVarU.f347441j1, i8Var.getMsgId(), d3VarN.h1(), d3VarN.k2(), d3VarN.F0(), str, i8Var.V0());
                        if (x8.D1(qVarU.f347461o1, 0) == x8.D1("1001", 0)) {
                            gVar.f440594f = i1Var.getActivity().getResources().getString(R.string.jjw, gVar.f440594f);
                            gVar.f440599k = com.tencent.mm.ui.chatting.y1.g(qVarU, i8Var.J0() == 1);
                            gVar.f440600l = com.tencent.mm.ui.chatting.y1.a(qVarU, i8Var.J0() == 1);
                            gVar.f440598j = com.tencent.mm.ui.chatting.y1.d(qVarU, i8Var.J0() == 1);
                        } else {
                            WalletQueryHbStatusEvent walletQueryHbStatusEvent = new WalletQueryHbStatusEvent();
                            walletQueryHbStatusEvent.f52310g.f214315a = qVarU.f347465p1;
                            walletQueryHbStatusEvent.e();
                            gVar.f440594f = i1Var.getActivity().getResources().getString(R.string.jjx, gVar.f440594f);
                            w10 w10Var = walletQueryHbStatusEvent.f52311h;
                            gVar.f440599k = com.tencent.mm.ui.chatting.y1.i(w10Var.f214437a, w10Var.f214438b, w10Var.f214439c, i8Var.J0() == 1, d3.E4(i1Var.f207066o), i1Var.f207066o, qVarU, null);
                            rn0.h hVarX = qVarU.x(rn0.c.class);
                            kotlin.jvm.internal.o.f(hVarX, "piece(...)");
                            int identifier = i1Var.getActivity().getResources().getIdentifier(((rn0.c) hVarX).f347216b, "drawable", a3.f181961b);
                            int iK = com.tencent.mm.ui.chatting.y1.k(w10Var.f214438b, w10Var.f214439c, i8Var.J0() == 1);
                            gVar.f440598j = iK;
                            if (iK <= 0) {
                                gVar.f440598j = identifier;
                            }
                        }
                    }
                    arrayList.add(gVar);
                    j16 = jA;
                }
                objArr = null;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            g1 g1Var = new g1(i1Var, arrayList, null);
            this.f207137d = 1;
            if (kotlinx.coroutines.l.g(f3Var, g1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
