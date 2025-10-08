package pb3;

import java.util.ArrayList;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;

/* loaded from: classes.dex */
public final class r0 {
    public r0(kotlin.jvm.internal.i iVar) {
    }

    public final kotlinx.coroutines.flow.j a(us4.i scope, qb3.d response) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(response, "response");
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        us4.i.d(scope, null, new q0(h2VarB, response, null), 1, null);
        return h2VarB;
    }

    public final qb3.d b(int i16, qb3.c request, di5.l creator) {
        int i17;
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(creator, "creator");
        qb3.d dVar = new qb3.d(request);
        int i18 = request.f335199b;
        if (i16 > i18) {
            int i19 = 0;
            while (true) {
                i17 = request.f335200c;
                arrayList = dVar.f335204c;
                if (i19 >= i17) {
                    break;
                }
                int i26 = i18 + i19;
                if (i18 + i19 < i16) {
                    arrayList.add(creator.invoke(Integer.valueOf(i26)));
                }
                i19++;
            }
            dVar.f335203b = arrayList.size() >= i17;
        } else {
            dVar.f335203b = false;
        }
        return dVar;
    }
}
