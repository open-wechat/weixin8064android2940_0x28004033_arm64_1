package li5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ki5.w;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.z;
import ni5.w3;

/* loaded from: classes11.dex */
public final /* synthetic */ class d extends z {

    /* renamed from: e, reason: collision with root package name */
    public static final d f298322e = new d();

    @Override // ki5.u
    public Object get(Object obj) {
        ki5.d dVar = (ki5.d) obj;
        o.g(dVar, "<this>");
        List listA = dVar.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ki5.e eVarI = ((w3) ((w) it.next())).i();
            ki5.d dVar2 = eVarI instanceof ki5.d ? (ki5.d) eVarI : null;
            if (dVar2 != null) {
                arrayList.add(dVar2);
            }
        }
        return arrayList;
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public String getName() {
        return "superclasses";
    }

    @Override // kotlin.jvm.internal.e
    public ki5.f getOwner() {
        return i0.b(f.class, "kotlin-reflection");
    }

    @Override // kotlin.jvm.internal.e
    public String getSignature() {
        return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
    }
}
