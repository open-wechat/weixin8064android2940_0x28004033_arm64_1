package wi5;

import java.util.Iterator;
import kk5.v2;

/* loaded from: classes14.dex */
public class g0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f392316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f392317e;

    public g0(j0 j0Var, v2 v2Var) {
        this.f392317e = j0Var;
        this.f392316d = v2Var;
    }

    @Override // di5.a
    public Object invoke() {
        tk5.q qVar = new tk5.q();
        Iterator it = this.f392317e.i().iterator();
        while (it.hasNext()) {
            qVar.add(((ti5.n0) it.next()).d(this.f392316d));
        }
        return qVar;
    }
}
