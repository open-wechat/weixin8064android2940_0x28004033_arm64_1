package hj5;

import di5.l;
import kk5.z0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes14.dex */
public final class h extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ ti5.g f262291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ti5.g gVar, i iVar, z0 z0Var, a aVar) {
        super(1);
        this.f262291d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lk5.l kotlinTypeRefiner = (lk5.l) obj;
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        ti5.g gVar = this.f262291d;
        if (!(gVar instanceof ti5.g)) {
            gVar = null;
        }
        if (gVar != null) {
            ak5.f.f(gVar);
        }
        return null;
    }
}
