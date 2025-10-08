package wi5;

import java.util.Collections;
import java.util.List;
import kk5.c2;

/* loaded from: classes14.dex */
public class o implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ sj5.g f392387d;

    /* renamed from: e */
    public final /* synthetic */ q f392388e;

    public o(q qVar, sj5.g gVar) {
        this.f392388e = qVar;
        this.f392387d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        kk5.r1.f291205e.getClass();
        kk5.r1 r1Var = kk5.r1.f291206f;
        c2 c2VarG = this.f392388e.g();
        List listEmptyList = Collections.emptyList();
        n nVar = new n(this);
        jk5.c0 NO_LOCKS = jk5.u.f280825e;
        kotlin.jvm.internal.o.f(NO_LOCKS, "NO_LOCKS");
        return kk5.r0.f(r1Var, c2VarG, listEmptyList, false, new dk5.o(NO_LOCKS, nVar));
    }
}
