package tp3;

import java.util.LinkedHashMap;
import oh5.f0;
import wk5.n0;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f366477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar) {
        super(1);
        this.f366477d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r state = (r) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof y)) {
            y yVar = (y) dVar;
            String selectInfo = yVar.f366499c;
            if (!(selectInfo == null || n0.K(selectInfo))) {
                String viewId = yVar.f366498b;
                kotlin.jvm.internal.o.g(viewId, "viewId");
                kotlin.jvm.internal.o.g(selectInfo, "selectInfo");
                LinkedHashMap linkedHashMap = (LinkedHashMap) state.f366486e;
                Object tVar = linkedHashMap.get(viewId);
                if (tVar == null) {
                    tVar = new t(viewId);
                    linkedHashMap.put(viewId, tVar);
                }
                t tVar2 = (t) tVar;
                tVar2.f366489c = selectInfo;
                if (tVar2.f366488b == null) {
                    tVar2.f366488b = selectInfo;
                }
            }
        }
        ft4.d dVar2 = state.f233567d;
        if (dVar2 != null && (dVar2 instanceof s)) {
        }
        return f0.f319900a;
    }
}
