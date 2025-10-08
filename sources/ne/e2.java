package ne;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f2 f310558d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(f2 f2Var) {
        super(0);
        this.f310558d = f2Var;
    }

    @Override // di5.a
    public Object invoke() {
        t0.b bVar;
        f2 f2Var = this.f310558d;
        if (f2Var.f310568h && f2Var.f310570m && f2Var.f310571n) {
            h21.r rVar = f2Var.f310564d;
            synchronized (rVar.f258349h) {
                Map map = rVar.g() ? rVar.f258351m : rVar.f258350i;
                if (map == null) {
                    bVar = null;
                } else {
                    bVar = new t0.b(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        h21.j jVar = ((h21.f) entry.getValue()).f258168u;
                        if (jVar != null) {
                            bVar.put(str, jVar);
                        }
                    }
                }
            }
            if (bVar != null) {
                f2 f2Var2 = this.f310558d;
                Iterator it = ((t0.i) bVar.entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    String str2 = (String) entry2.getKey();
                    h21.j jVar2 = (h21.j) entry2.getValue();
                    if (f2Var2.a(jVar2 != null ? jVar2.f258221a : null)) {
                        f2Var2.f310574q.a(str2, 1);
                        return Boolean.TRUE;
                    }
                    f2Var2.f310574q.a(str2, 0);
                }
            }
        }
        return Boolean.FALSE;
    }
}
