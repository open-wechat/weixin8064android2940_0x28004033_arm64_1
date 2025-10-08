package sz2;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u1 f359949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(u1 u1Var) {
        super(1);
        this.f359949d = u1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.w wVar = (x25.w) state.a(x25.w.class);
        u1 u1Var = this.f359949d;
        if (wVar != null) {
            if (!wk5.n0.K(wVar.f419654c)) {
                ft4.e eVar = wVar.f233568a;
                if (eVar != null && (eVar instanceof x25.x)) {
                    x25.x xVar = (x25.x) eVar;
                    u1Var.getClass();
                    StringBuilder sb6 = new StringBuilder("startSearch ");
                    String str = xVar.f419658b;
                    sb6.append(str);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", sb6.toString(), null);
                    ArrayList arrayList = u1Var.f359989e;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
                    }
                    arrayList.clear();
                    HashMap map = new HashMap();
                    kotlinx.coroutines.flow.h2 h2VarB = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);
                    fs2.t tVar = new fs2.t();
                    tVar.f233110b = 16;
                    tVar.f233120l = hs2.b.f264699d;
                    tVar.f233115g = new int[]{131072};
                    tVar.f233122n = (q3) ((oh5.n) u1Var.f359988d).getValue();
                    tVar.f233121m = new n1(u1Var, xVar, h2VarB, 0, false, 12, null);
                    tVar.f233124p = true;
                    tVar.f233111c = str;
                    fs2.c cVarOb = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", "startSearch " + cVarOb.hashCode(), null);
                    arrayList.add(cVarOb);
                    LifecycleScope lifecycleScopeB3 = u1Var.B3();
                    if (lifecycleScopeB3 != null) {
                        us4.i.d(lifecycleScopeB3, null, new r1(h2VarB, map, u1Var, xVar, null), 1, null);
                    }
                }
                u1.I3(u1Var).k().setVisibility(8);
                u1.I3(u1Var).h().setVisibility(0);
            } else {
                u1.I3(u1Var).k().setVisibility(0);
                u1.I3(u1Var).h().setVisibility(8);
                u1Var.J3();
                wVar.f419655d.invoke();
            }
        }
        x25.u uVar = (x25.u) state.a(x25.u.class);
        if (uVar != null) {
            if (!wk5.n0.K(uVar.f419646c)) {
                u1.I3(u1Var).k().setVisibility(8);
                u1.I3(u1Var).h().setVisibility(0);
            } else {
                u1.I3(u1Var).k().setVisibility(0);
                u1.I3(u1Var).h().setVisibility(8);
                u1Var.J3();
                uVar.f419647d.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
