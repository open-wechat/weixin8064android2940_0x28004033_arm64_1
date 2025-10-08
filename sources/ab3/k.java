package ab3;

import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.r;
import wq4.h05;
import wq4.j05;
import wq4.zl5;
import zk5.k0;

/* loaded from: classes4.dex */
public final class k extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final j05 f2168d;

    public k(j05 previewItemObj) {
        o.g(previewItemObj, "previewItemObj");
        this.f2168d = previewItemObj;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        o.g(scope, "scope");
        o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        j05 j05Var = this.f2168d;
        int size = j05Var.f402011e.size();
        for (int i16 = 0; i16 < size; i16++) {
            zl5 zl5Var = (zl5) j05Var.f402011e.get(i16);
            h05 h05Var = zl5Var.f416171d;
            if (h05Var != null) {
                boolean z16 = o.b(j05Var.f402012f, zl5Var.f416172e) && o.b(j05Var.f402013g, h05Var.f400444d);
                ArrayList arrayList = dVar.f335204c;
                String str = h05Var.f400444d;
                if (str == null) {
                    str = "";
                }
                String str2 = zl5Var.f416172e;
                j jVar = new j(str, 0, h05Var, str2 != null ? str2 : "");
                jVar.f2165h = true;
                jVar.f2166i = z16;
                arrayList.add(jVar);
            }
        }
        k0Var.g(dVar);
        return new r(k0Var);
    }
}
