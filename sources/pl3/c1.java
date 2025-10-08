package pl3;

import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class c1 extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f328170d;

    /* renamed from: e, reason: collision with root package name */
    public final String f328171e;

    /* renamed from: f, reason: collision with root package name */
    public final List f328172f;

    public c1(String dirPath, String pickFileName) {
        kotlin.jvm.internal.o.g(dirPath, "dirPath");
        kotlin.jvm.internal.o.g(pickFileName, "pickFileName");
        this.f328170d = dirPath;
        this.f328171e = pickFileName;
        this.f328172f = new ArrayList();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        pb3.r0 r0Var = pb3.s0.f326480a;
        return r0Var.a(scope, r0Var.b(((ArrayList) this.f328172f).size(), request, new a1(this)));
    }

    @Override // qb3.f
    public void onCreate() {
        List list = this.f328172f;
        ((ArrayList) list).clear();
        Iterable iterableT = w6.t(this.f328170d, false);
        int i16 = 0;
        for (Object obj : ph5.n0.D0(iterableT != null ? ph5.n0.Q0(iterableT) : ph5.p0.f327427d, b1.f328162d)) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            com.tencent.mm.vfs.x1 x1Var = (com.tencent.mm.vfs.x1) obj;
            if (kotlin.jvm.internal.o.b(this.f328171e, x1Var.f199918b)) {
                ((ArrayList) list).add(new i1(x1Var, -1, true));
            } else {
                ((ArrayList) list).add(new i1(x1Var, i16, false));
            }
            i16 = i17;
        }
    }
}
