package y62;

import kotlin.coroutines.Continuation;
import wq4.xs1;

/* loaded from: classes3.dex */
public final class cl implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f430383d;

    public cl(fl flVar) {
        this.f430383d = flVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        j72.o1 o1Var;
        xs1 xs1Var = (xs1) obj;
        fl flVar = this.f430383d;
        com.tencent.mm.sdk.platformtools.m2.j(flVar.f430646m, "updateMetaInfo", null);
        if (xs1Var != null && (o1Var = flVar.f430648o) != null) {
            o1Var.d(xs1Var);
        }
        return oh5.f0.f319900a;
    }
}
