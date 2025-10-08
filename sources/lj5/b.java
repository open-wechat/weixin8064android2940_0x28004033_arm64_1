package lj5;

import java.util.ArrayList;
import java.util.List;
import ti5.x1;

/* loaded from: classes14.dex */
public final class b extends c implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f298409d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, u0 signature) {
        super(dVar, signature);
        kotlin.jvm.internal.o.g(signature, "signature");
        this.f298409d = dVar;
    }

    public m0 c(int i16, sj5.b classId, x1 source) {
        kotlin.jvm.internal.o.g(classId, "classId");
        kotlin.jvm.internal.o.g(source, "source");
        u0 signature = this.f298413a;
        kotlin.jvm.internal.o.g(signature, "signature");
        u0 u0Var = new u0(signature.f298484a + '@' + i16, null);
        d dVar = this.f298409d;
        List arrayList = (List) dVar.f298419b.get(u0Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            dVar.f298419b.put(u0Var, arrayList);
        }
        return dVar.f298418a.r(classId, source, arrayList);
    }
}
