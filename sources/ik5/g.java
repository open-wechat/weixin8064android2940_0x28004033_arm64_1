package ik5;

import java.util.Collection;

/* loaded from: classes14.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f270707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(0);
        this.f270707d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f270707d;
        ((lk5.k) hVar.f270709g).getClass();
        x classDescriptor = hVar.f270712j;
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        Collection collectionA = ((kk5.l) classDescriptor.g()).a();
        kotlin.jvm.internal.o.f(collectionA, "getSupertypes(...)");
        return collectionA;
    }
}
