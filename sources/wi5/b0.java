package wi5;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public class b0 implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f392267d;

    public b0(d0 d0Var, e0 e0Var) {
        this.f392267d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f392267d;
        d0Var.getClass();
        HashSet hashSet = new HashSet();
        for (sj5.g gVar : (Set) d0Var.f392276e.f392291p.invoke()) {
            bj5.d dVar = bj5.d.f16556i;
            hashSet.addAll(d0Var.d(gVar, dVar));
            hashSet.addAll(d0Var.e(gVar, dVar));
        }
        return hashSet;
    }
}
