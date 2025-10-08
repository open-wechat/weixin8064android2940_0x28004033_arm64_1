package wj5;

import kk5.b2;
import kk5.o0;

/* loaded from: classes14.dex */
public final class y extends b2 {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f392545i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(boolean z16, boolean z17, z zVar, lk5.j jVar, lk5.l lVar) {
        super(z16, z17, true, zVar, jVar, lVar);
        this.f392545i = zVar;
    }

    @Override // kk5.b2
    public boolean b(nk5.i subType, nk5.i superType) {
        kotlin.jvm.internal.o.g(subType, "subType");
        kotlin.jvm.internal.o.g(superType, "superType");
        if (!(subType instanceof o0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (superType instanceof o0) {
            return ((Boolean) this.f392545i.f392550e.invoke(subType, superType)).booleanValue();
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
