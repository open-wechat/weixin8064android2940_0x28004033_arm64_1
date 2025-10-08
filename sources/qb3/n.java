package qb3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import oh5.f0;
import ph5.g0;
import ph5.h0;
import ph5.n0;

/* loaded from: classes.dex */
public final class n extends a {

    /* renamed from: d */
    public final ArrayList f335228d;

    /* renamed from: e */
    public int f335229e;

    /* renamed from: f */
    public final HashMap f335230f;

    public n(f... dataSource) {
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        ArrayList arrayList = new ArrayList();
        this.f335228d = arrayList;
        h0.v(arrayList, dataSource);
        if (arrayList.size() > 1) {
            g0.t(arrayList, new m());
        }
        this.f335230f = new HashMap();
    }

    public static final Object d(n nVar, us4.i iVar, c cVar, d dVar, h2 h2Var, Continuation continuation) {
        Object objEmit;
        f fVar = (f) n0.Y(nVar.f335228d, nVar.f335229e);
        return ((fVar == null || us4.i.d(iVar, null, new l(fVar, iVar, cVar, dVar, nVar, h2Var, null), 1, null) == null) && (objEmit = h2Var.emit(dVar, continuation)) == uh5.a.f373049d) ? objEmit : f0.f319900a;
    }

    @Override // qb3.a
    public f b(f dataSource) {
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f335228d);
        if (dataSource instanceof n) {
            arrayList.addAll(((n) dataSource).f335228d);
        } else {
            arrayList.add(dataSource);
        }
        f[] fVarArr = (f[]) arrayList.toArray(new f[0]);
        return new n((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        StringBuilder sb6 = new StringBuilder("getData request:");
        int i16 = request.f335199b;
        sb6.append(i16);
        sb6.append(" dataSourceIndex:");
        sb6.append(this.f335229e);
        sb6.append(" dataSourceSize:");
        sb6.append(this.f335228d.size());
        m2.j("MicroMsg.Mvvm.MergeDataSource", sb6.toString(), null);
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        HashMap map = this.f335230f;
        Integer numValueOf = Integer.valueOf(this.f335229e);
        Object obj = map.get(numValueOf);
        if (obj == null) {
            obj = 0;
            map.put(numValueOf, obj);
        }
        us4.i.d(scope, null, new j(this, scope, new c(request.f335198a, i16 - ((Number) obj).intValue(), request.f335200c, null, 8, null), new d(request), h2VarB, null), 1, null);
        return h2VarB;
    }

    @Override // qb3.f
    public void onCreate() {
        this.f335229e = 0;
        HashMap map = this.f335230f;
        map.clear();
        map.put(0, 0);
        Iterator it = this.f335228d.iterator();
        while (it.hasNext()) {
            ((f) it.next()).onCreate();
        }
    }
}
