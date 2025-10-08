package ni5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f311715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var) {
        super(0);
        this.f311715d = n2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    @Override // di5.a
    public Object invoke() {
        ?? C;
        n2 n2Var = this.f311715d;
        yi5.g gVarA = n2.a(n2Var);
        if (gVarA == null) {
            return dk5.r.f212256b;
        }
        ki5.v vVar = o1.f311731b[0];
        Object objInvoke = n2Var.f311732a.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        yi5.a aVar = ((yi5.k) objInvoke).f437119b;
        aVar.getClass();
        ConcurrentHashMap concurrentHashMap = aVar.f437107c;
        sj5.b bVarA = gVarA.a();
        Object objA = concurrentHashMap.get(bVarA);
        if (objA == null) {
            sj5.c cVarH = gVarA.a().h();
            kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
            mj5.c cVar = gVarA.f437113b;
            mj5.b bVar = cVar.f305641a;
            mj5.b bVar2 = mj5.b.f305637n;
            lj5.x xVar = aVar.f437105a;
            if (bVar == bVar2) {
                String[] strArr = bVar == bVar2 ? cVar.f305643c : null;
                List listF = strArr != null ? ph5.v.f(strArr) : null;
                if (listF == null) {
                    listF = ph5.p0.f327427d;
                }
                C = new ArrayList();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    sj5.b bVarL = sj5.b.l(new sj5.c(bk5.d.d((String) it.next()).f16868a.replace('/', '.')));
                    kotlin.jvm.internal.o.g(xVar.c().f248010c, "<this>");
                    lj5.q0 q0VarA = lj5.l0.a(aVar.f437106b, bVarL, rj5.g.f346667g);
                    if (q0VarA != null) {
                        C.add(q0VarA);
                    }
                }
            } else {
                C = ph5.b0.c(gVarA);
            }
            wi5.y yVar = new wi5.y(xVar.c().f248009b, cVarH);
            ArrayList arrayList = new ArrayList();
            Iterator it5 = C.iterator();
            while (it5.hasNext()) {
                dk5.s sVarA = xVar.a(yVar, (lj5.q0) it5.next());
                if (sVarA != null) {
                    arrayList.add(sVarA);
                }
            }
            List listQ0 = ph5.n0.Q0(arrayList);
            objA = dk5.c.f212209d.a("package " + cVarH + " (" + gVarA + ')', listQ0);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, objA);
            if (objPutIfAbsent != null) {
                objA = objPutIfAbsent;
            }
        }
        kotlin.jvm.internal.o.f(objA, "getOrPut(...)");
        return (dk5.s) objA;
    }
}
