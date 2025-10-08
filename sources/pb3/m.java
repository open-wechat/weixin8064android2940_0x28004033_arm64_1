package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f326452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f326453f;

    public m(MvvmList mvvmList, k kVar, n0 n0Var) {
        this.f326451d = mvvmList;
        this.f326452e = kVar;
        this.f326453f = n0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objI;
        qb3.d dVar = (qb3.d) obj;
        int i16 = dVar.f335202a.f335198a;
        MvvmList mvvmList = this.f326451d;
        int i17 = mvvmList.f143247w.get();
        oh5.f0 f0Var = oh5.f0.f319900a;
        qb3.c cVar = dVar.f335202a;
        if (i16 != i17) {
            m2.j(mvvmList.c(), "create getData not same loadId current:" + mvvmList.f143247w.get() + " resp:" + cVar.f335198a, null);
            return f0Var;
        }
        String strC = mvvmList.c();
        StringBuilder sb6 = new StringBuilder("getData continueFlag:");
        sb6.append(dVar.f335203b);
        sb6.append(" size:");
        ArrayList arrayList = dVar.f335204c;
        sb6.append(arrayList.size());
        sb6.append(" offset:");
        ArrayList arrayList2 = mvvmList.f143240p;
        sb6.append(arrayList2.size());
        sb6.append(" loadId:");
        sb6.append(cVar.f335198a);
        m2.j(strC, sb6.toString(), null);
        mvvmList.f143236i = dVar.f335203b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d dVar2 = (d) it.next();
            if (!arrayList2.contains(dVar2)) {
                arrayList2.add(dVar2);
            }
        }
        mvvmList.j(false);
        mvvmList.k(this.f326452e, false);
        mvvmList.g(new qb3.o(qb3.p.f335233d, dVar), 0);
        return (mvvmList.f143236i && this.f326453f.a() && (objI = MvvmList.i(this.f326451d, cVar.f335198a, dVar.f335205d, 0, null, continuation, 12, null)) == uh5.a.f373049d) ? objI : f0Var;
    }
}
