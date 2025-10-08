package ik5;

import java.util.LinkedHashMap;
import ti5.x1;

/* loaded from: classes14.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f270732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f270733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, x xVar) {
        super(1);
        this.f270732d = nVar;
        this.f270733e = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sj5.g name = (sj5.g) obj;
        kotlin.jvm.internal.o.g(name, "name");
        n nVar = this.f270732d;
        nj5.c0 c0Var = (nj5.c0) ((LinkedHashMap) nVar.f270743a).get(name);
        if (c0Var == null) {
            return null;
        }
        x xVar = this.f270733e;
        return wi5.e0.u0(xVar.f270774r.f248040a.f248008a, xVar, name, nVar.f270745c, new a(xVar.f270774r.f248040a.f248008a, new k(xVar, c0Var)), x1.f364928a);
    }
}
