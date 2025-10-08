package j35;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d0 f276589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0 d0Var) {
        super(1);
        this.f276589d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.w wVar = (x25.w) state.a(x25.w.class);
        d0 d0Var = this.f276589d;
        if (wVar != null) {
            if (!wk5.n0.K(wVar.f419654c)) {
                ft4.e eVar = wVar.f233568a;
                if (eVar != null && (eVar instanceof x25.x)) {
                    x25.x xVar = (x25.x) eVar;
                    d0Var.getClass();
                    StringBuilder sb6 = new StringBuilder("startSearch ");
                    String str = xVar.f419658b;
                    sb6.append(str);
                    m2.j("MicroMsg.SelectChatroomConversationSearchUIC", sb6.toString(), null);
                    ArrayList arrayList = d0Var.f276536e;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
                    }
                    arrayList.clear();
                    HashMap map = new HashMap();
                    h2 h2VarB = q2.b(0, 0, null, 7, null);
                    fs2.t tVar = new fs2.t();
                    tVar.f233111c = str;
                    tVar.f233120l = hs2.a.f264698d;
                    tVar.f233110b = 32;
                    tVar.f233122n = (q3) ((oh5.n) d0Var.f276535d).getValue();
                    tVar.f233121m = new v(d0Var, xVar, h2VarB, 0, false, 12, null);
                    tVar.f233118j.addAll(state.f419611p);
                    tVar.f233124p = true;
                    fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
                    m2.j("MicroMsg.SelectChatroomConversationSearchUIC", "startSearch " + cVarOb.hashCode(), null);
                    arrayList.add(cVarOb);
                    LifecycleScope lifecycleScopeB3 = d0Var.B3();
                    if (lifecycleScopeB3 != null) {
                        us4.i.d(lifecycleScopeB3, null, new b0(h2VarB, map, d0Var, xVar, null), 1, null);
                    }
                }
                d0.I3(d0Var).k().setVisibility(8);
                d0.I3(d0Var).h().setVisibility(0);
            } else {
                d0.I3(d0Var).k().setVisibility(0);
                d0.I3(d0Var).h().setVisibility(8);
                d0Var.J3();
                wVar.f419655d.invoke();
            }
        }
        x25.u uVar = (x25.u) state.a(x25.u.class);
        if (uVar != null) {
            if (!wk5.n0.K(uVar.f419646c)) {
                d0.I3(d0Var).k().setVisibility(8);
                d0.I3(d0Var).h().setVisibility(0);
            } else {
                d0.I3(d0Var).k().setVisibility(0);
                d0.I3(d0Var).h().setVisibility(8);
                d0Var.J3();
                uVar.f419647d.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
