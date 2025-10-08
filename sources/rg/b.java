package rg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f345236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(0);
        this.f345236d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.l lVar;
        d dVar = this.f345236d;
        if (dVar.f436284a.f423264d.f423230t) {
            return ph5.p0.f327427d;
        }
        Map map = dVar.f436381c;
        kotlin.jvm.internal.o.f(map, "access$getMTaskJiffiesTrace$p$s-730001956(...)");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            yg.f fVar = (yg.f) ((Map.Entry) it.next()).getValue();
            yg.f fVarM = dVar.m(fVar.f436365e, fVar.f436364d);
            if (fVarM == null) {
                lVar = null;
            } else {
                yg.f fVar2 = (yg.f) new yg.e(fVarM, fVar, fVarM).f436476c;
                lVar = new oh5.l(fVar2.f436365e, fVar2.f436367g.f436542a);
            }
            arrayList.add(lVar);
        }
        return ph5.n0.Q0(ph5.n0.T(arrayList));
    }
}
