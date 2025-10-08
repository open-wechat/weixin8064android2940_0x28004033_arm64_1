package e35;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import oh5.f0;
import ph5.c0;
import ph5.n0;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public final class h implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f218321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f218322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.x f218323f;

    public h(HashMap map, k kVar, x25.x xVar) {
        this.f218321d = map;
        this.f218322e = kVar;
        this.f218323f = xVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list;
        fs2.u uVar = (fs2.u) obj;
        Integer num = new Integer(0);
        HashMap map = this.f218321d;
        map.put(num, uVar);
        k kVar = this.f218322e;
        ft4.f fVarD3 = kVar.D3();
        if (fVarD3 != null) {
            ArrayList arrayList = new ArrayList();
            e2 e2Var = (e2) ((oh5.n) kVar.f218334h).getValue();
            if (e2Var != null) {
                List resultList = uVar.f233130e;
                kotlin.jvm.internal.o.f(resultList, "resultList");
                fs2.w wVar = (fs2.w) n0.Y(resultList, 0);
                if (wVar != null) {
                    wVar.f233162v = uVar.f233129d;
                } else {
                    wVar = null;
                }
                if (wVar != null && (list = wVar.f233154n) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    int i16 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            c0.p();
                            throw null;
                        }
                        fs2.k kVar2 = (fs2.k) next;
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(kVar2.f233084e, true);
                        if (!d3VarN.v2()) {
                            v25.b bVar = new v25.b(e2Var, kVar2, uVar.f233129d, i16, 0, null, 48, null);
                            s25.h hVar = s25.j.G;
                            int i18 = s25.j.S;
                            String strH1 = d3VarN.h1();
                            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                            arrayList.add(v25.b.f377975g.b(kVar.getActivity(), hVar.a(strH1, i18, 0), d3VarN, i18, bVar));
                        }
                        i16 = i17;
                    }
                }
            }
            fVarD3.v(new x25.t(this.f218323f, map, arrayList));
        }
        return f0.f319900a;
    }
}
