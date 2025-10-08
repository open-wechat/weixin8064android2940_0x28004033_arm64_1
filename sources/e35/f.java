package e35;

import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import oh5.f0;
import wk5.n0;
import x25.l0;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f218319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar) {
        super(1);
        this.f218319d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.w wVar = (x25.w) state.a(x25.w.class);
        k kVar = this.f218319d;
        if (wVar != null) {
            if (!n0.K(wVar.f419654c)) {
                ft4.e eVar = wVar.f233568a;
                if (eVar != null && (eVar instanceof x25.x)) {
                    x25.x xVar = (x25.x) eVar;
                    kVar.getClass();
                    StringBuilder sb6 = new StringBuilder("startSearch ");
                    String str = xVar.f419658b;
                    sb6.append(str);
                    m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", sb6.toString(), null);
                    ArrayList arrayList = kVar.f218331e;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((d0) ((es2.z) bv4.n0.c(es2.z.class))).ma((fs2.c) it.next());
                    }
                    arrayList.clear();
                    HashMap map = new HashMap();
                    h2 h2VarB = q2.b(0, 0, null, 7, null);
                    fs2.t tVar = new fs2.t();
                    tVar.f233112d = (String) ((oh5.n) kVar.f218333g).getValue();
                    tVar.f233111c = str;
                    tVar.f233110b = 12;
                    tVar.f233122n = (q3) ((oh5.n) kVar.f218330d).getValue();
                    tVar.f233121m = new b(kVar, xVar, h2VarB, 0, false, 12, null);
                    tVar.f233118j.addAll(state.f419611p);
                    tVar.f233119k.addAll((List) ((oh5.n) kVar.f218335i).getValue());
                    tVar.f233124p = true;
                    fs2.c cVarOb = ((d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
                    m2.j("MicroMsg.SelectContactChatRoomMemberSearchUIC", "startSearch " + cVarOb.hashCode(), null);
                    arrayList.add(cVarOb);
                    LifecycleScope lifecycleScopeB3 = kVar.B3();
                    if (lifecycleScopeB3 != null) {
                        us4.i.d(lifecycleScopeB3, null, new i(h2VarB, map, kVar, xVar, null), 1, null);
                    }
                }
                k.I3(kVar).k().setVisibility(8);
                k.I3(kVar).h().setVisibility(0);
            } else {
                k.I3(kVar).k().setVisibility(0);
                k.I3(kVar).h().setVisibility(8);
                kVar.J3();
                wVar.f419655d.invoke();
            }
        }
        x25.u uVar = (x25.u) state.a(x25.u.class);
        if (uVar != null) {
            if (!n0.K(uVar.f419646c)) {
                k.I3(kVar).k().setVisibility(8);
                k.I3(kVar).h().setVisibility(0);
            } else {
                k.I3(kVar).k().setVisibility(0);
                k.I3(kVar).h().setVisibility(8);
                kVar.J3();
                uVar.f419647d.invoke();
            }
        }
        return f0.f319900a;
    }
}
