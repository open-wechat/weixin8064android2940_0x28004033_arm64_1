package si5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kk5.o0;

/* loaded from: classes14.dex */
public class q implements tk5.d {

    /* renamed from: a, reason: collision with root package name */
    public final b0 f356725a;

    public q(b0 b0Var) {
        this.f356725a = b0Var;
    }

    @Override // tk5.d
    public Iterable a(Object obj) {
        b0 this$0 = this.f356725a;
        kotlin.jvm.internal.o.g(this$0, "this$0");
        Collection collectionA = ((ti5.g) obj).g().a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            ti5.j jVarI = ((o0) it.next()).w0().i();
            gj5.r rVarF = null;
            ti5.j jVarA = jVarI != null ? jVarI.a() : null;
            ti5.g gVar = jVarA instanceof ti5.g ? (ti5.g) jVarA : null;
            if (gVar != null && (rVarF = this$0.f(gVar)) == null) {
                rVarF = gVar;
            }
            if (rVarF != null) {
                arrayList.add(rVarF);
            }
        }
        return arrayList;
    }
}
