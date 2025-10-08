package ni5;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* loaded from: classes14.dex */
public class g4 extends kotlin.jvm.internal.j0 {
    public static u1 j(kotlin.jvm.internal.e eVar) {
        ki5.f owner = eVar.getOwner();
        return owner instanceof u1 ? (u1) owner : k.f311692e;
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.g a(kotlin.jvm.internal.l lVar) {
        u1 container = j(lVar);
        String name = lVar.getName();
        String signature = lVar.getSignature();
        Object boundReceiver = lVar.getBoundReceiver();
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(signature, "signature");
        return new y1(container, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.d b(Class cls) {
        return h.a(cls);
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.f c(Class jClass, String str) {
        Object objPutIfAbsent;
        a aVar = h.f311672a;
        kotlin.jvm.internal.o.g(jClass, "jClass");
        i iVar = (i) h.f311673b;
        iVar.getClass();
        ConcurrentHashMap concurrentHashMap = iVar.f311678b;
        Object objInvoke = concurrentHashMap.get(jClass);
        if (objInvoke == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, (objInvoke = iVar.f311677a.invoke(jClass)))) != null) {
            objInvoke = objPutIfAbsent;
        }
        return (ki5.f) objInvoke;
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.j d(kotlin.jvm.internal.r rVar) {
        return new b2(j(rVar), rVar.getName(), rVar.getSignature(), rVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.l e(kotlin.jvm.internal.t tVar) {
        return new e2(j(tVar), tVar.getName(), tVar.getSignature(), tVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.s f(kotlin.jvm.internal.x xVar) {
        return new y2(j(xVar), xVar.getName(), xVar.getSignature(), xVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.j0
    public ki5.u g(kotlin.jvm.internal.z zVar) {
        return new c3(j(zVar), zVar.getName(), zVar.getSignature(), zVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.j0
    public String h(kotlin.jvm.internal.k kVar) throws IOException {
        y1 y1VarB;
        kotlin.jvm.internal.o.g(kVar, "<this>");
        Metadata metadata = (Metadata) kVar.getClass().getAnnotation(Metadata.class);
        y1 y1Var = null;
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                String[] strings = metadata.d2();
                rj5.j jVar = rj5.j.f346674a;
                kotlin.jvm.internal.o.g(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(rj5.a.b(strArrD1));
                rj5.h hVarG = rj5.j.f346674a.g(byteArrayInputStream, strings);
                uj5.d dVar = (uj5.d) nj5.j0.B;
                uj5.l lVar = rj5.j.f346675b;
                dVar.getClass();
                uj5.h hVar = new uj5.h(byteArrayInputStream);
                uj5.h0 h0Var = (uj5.h0) dVar.a(hVar, lVar);
                try {
                    hVar.a(0);
                    dVar.b(h0Var);
                    nj5.j0 j0Var = (nj5.j0) h0Var;
                    rj5.g gVar = new rj5.g(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = kVar.getClass();
                    nj5.v1 v1Var = j0Var.f312113v;
                    kotlin.jvm.internal.o.f(v1Var, "getTypeTable(...)");
                    y1Var = new y1(k.f311692e, (ti5.v1) o4.f(cls, j0Var, hVarG, new pj5.k(v1Var), gVar, mi5.d.f305565d));
                } catch (uj5.z e16) {
                    e16.f373541d = h0Var;
                    throw e16;
                }
            }
        }
        if (y1Var == null || (y1VarB = o4.b(y1Var)) == null) {
            return super.h(kVar);
        }
        j4 j4Var = j4.f311690a;
        ti5.n0 n0VarL = y1VarB.l();
        StringBuilder sb6 = new StringBuilder();
        j4Var.a(sb6, n0VarL);
        List listV = n0VarL.V();
        kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
        ph5.n0.d0(listV, sb6, ", ", "(", ")", 0, null, i4.f311683d, 48, null);
        sb6.append(" -> ");
        kk5.o0 returnType = n0VarL.getReturnType();
        kotlin.jvm.internal.o.d(returnType);
        sb6.append(j4Var.d(returnType));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // kotlin.jvm.internal.j0
    public String i(kotlin.jvm.internal.q qVar) {
        return h(qVar);
    }
}
