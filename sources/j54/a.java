package j54;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public interface a extends h54.a {
    static /* synthetic */ int b(a aVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStatusTotalNum");
        }
        if ((i16 & 1) != 0) {
            str = null;
        }
        return aVar.m(str);
    }

    static boolean i(a aVar, b64.f item, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i16 & 2) != 0) {
            u44.c cVar = u44.c.f369894a;
            o.g(item, "item");
            z16 = !((item.F0() & 16) != 0);
        }
        return aVar.p(item, z16);
    }

    static boolean q(a aVar, b64.f item, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insert");
        }
        if ((i16 & 2) != 0) {
            u44.c cVar = u44.c.f369894a;
            o.g(item, "item");
            z16 = !((item.F0() & 16) != 0);
        }
        return aVar.u(item, z16);
    }

    b64.f c(String str);

    boolean d(String str, int i16);

    int e();

    boolean f(b64.f fVar);

    List g(String str, String str2, boolean z16);

    List h(String str, ArrayList arrayList);

    b64.f j(String str, int i16);

    void k(String str, String str2);

    boolean l(String str);

    int m(String str);

    List n(String str);

    int o(String str);

    boolean p(b64.f fVar, boolean z16);

    b64.f r(String str);

    boolean s(String str, String str2);

    boolean t();

    boolean u(b64.f fVar, boolean z16);

    List v(String str, ArrayList arrayList);
}
