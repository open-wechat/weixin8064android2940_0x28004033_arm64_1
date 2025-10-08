package d35;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(l2 l2Var, Continuation continuation) {
        super(2, continuation);
        this.f207985d = l2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f207985d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        v1 v1Var = (v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ArrayList arrayList;
        r25.s sVar;
        boolean z16;
        s25.j jVarA;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", "handleMsgFoldClick() lifecycleScope launch default", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        l2 l2Var = this.f207985d;
        rb3.a aVarI3 = l2Var.I3();
        com.tencent.mm.ui.mvvm.uic.conversation.recent.h hVar = aVarI3 instanceof com.tencent.mm.ui.mvvm.uic.conversation.recent.h ? (com.tencent.mm.ui.mvvm.uic.conversation.recent.h) aVarI3 : null;
        if (hVar == null || (sVar = (r25.s) ((oh5.n) hVar.f196152d).getValue()) == null) {
            arrayList = null;
        } else {
            lt4.i0 i0Var = gl.f2.K;
            lt4.a aVar2 = gl.f2.L;
            lt4.d0 d0VarG = i0Var.g(ph5.b0.c(aVar2));
            lt4.a aVar3 = gl.f2.Q;
            d0VarG.f300465d = aVar3.j("message_fold");
            d0VarG.f300467f = ph5.b0.c(new zu4.f());
            lt4.g0 g0VarA = d0VarG.a();
            lt4.d0 d0VarG2 = i0Var.g(ph5.c0.i(aVar2, gl.f2.P));
            d0VarG2.f300465d = aVar3.m().d(gl.f2.M.o(0));
            d0VarG2.f300467f = ph5.b0.c(new zu4.f());
            List listK = d0VarG2.a().k(sVar.e().L2(), com.tencent.mm.storage.p3.class);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) listK).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().L((com.tencent.mm.storage.p3) next)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((com.tencent.mm.storage.p3) it5.next()).l1());
            }
            List listL = g0VarA.l(sVar.e().L2());
            ((ArrayList) listL).addAll(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(sVar.d(new ArrayList(listL)));
            List listC = zu4.h.f447592a.c(ph5.c0.i(gl.f2.L, gl.f2.N, gl.f2.P), arrayList4);
            Map mapD = zs4.b.d(zu4.e.f447591a.f(listL), r25.q.f341721d);
            arrayList = new ArrayList();
            Iterator it6 = ((ArrayList) listC).iterator();
            int i16 = 0;
            while (it6.hasNext()) {
                Object next2 = it6.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) next2;
                com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) ((LinkedHashMap) mapD).get(p3Var.l1());
                if (d3Var == null) {
                    d3Var = new com.tencent.mm.storage.d3(p3Var.l1());
                }
                com.tencent.mm.storage.d3 d3Var2 = d3Var;
                w25.e eVar = new w25.e(p3Var.F0(), p3Var.O0(), null, null, 0, 0, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().L(p3Var), 60, null);
                s25.h hVar2 = s25.j.G;
                int i18 = s25.j.V;
                String strH1 = d3Var2.h1();
                Iterator it7 = it6;
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                String id6 = hVar2.a(strH1, i18, 0);
                Set set = nt0.b2.f314095a;
                boolean z17 = set != null && ((HashSet) set).contains(p3Var.l1());
                w25.d dVar = w25.e.f388676h;
                if (z17) {
                    AppCompatActivity activity = sVar.f341723d;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    kotlin.jvm.internal.o.g(id6, "id");
                    jVarA = dVar.a(activity, id6, d3Var2, i18, eVar, i18);
                    z16 = true;
                    jVarA.f351547z = true;
                    jVarA.A = true;
                } else {
                    z16 = true;
                    jVarA = dVar.a(sVar.f341723d, id6, d3Var2, i18, eVar, (32 & 32) != 0 ? i18 : 0);
                }
                arrayList.add(jVarA);
                i16 = i17;
                it6 = it7;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", "handleMsgFoldClick() real time getPlaceTopConversations cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + " items:" + arrayList, null);
        l2Var.Q3(arrayList);
        l2 l2Var2 = this.f207985d;
        d05.e.launchUI$default(l2Var2, null, null, new u1(arrayList, l2Var2, null), 3, null);
        return oh5.f0.f319900a;
    }
}
