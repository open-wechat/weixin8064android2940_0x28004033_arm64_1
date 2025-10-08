package pl5;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class o0 extends ql5.a {
    @Override // ql5.a
    public Socket a(t tVar, a aVar, sl5.j jVar) {
        Iterator it = ((ArrayDeque) tVar.f328617d).iterator();
        while (it.hasNext()) {
            sl5.d dVar = (sl5.d) it.next();
            if (dVar.g(aVar, null)) {
                if ((dVar.f357281h != null) && dVar != jVar.b()) {
                    if (jVar.f357315n != null || ((ArrayList) jVar.f357311j.f357287n).size() != 1) {
                        throw new IllegalStateException();
                    }
                    Reference reference = (Reference) ((ArrayList) jVar.f357311j.f357287n).get(0);
                    Socket socketC = jVar.c(true, false, false);
                    jVar.f357311j = dVar;
                    ((ArrayList) dVar.f357287n).add(reference);
                    return socketC;
                }
            }
        }
        return null;
    }

    @Override // ql5.a
    public sl5.d b(t tVar, a aVar, sl5.j jVar, d1 d1Var) {
        Iterator it = ((ArrayDeque) tVar.f328617d).iterator();
        while (it.hasNext()) {
            sl5.d dVar = (sl5.d) it.next();
            if (dVar.g(aVar, d1Var)) {
                jVar.a(dVar, true);
                return dVar;
            }
        }
        return null;
    }
}
