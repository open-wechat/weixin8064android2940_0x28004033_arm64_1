package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public final class h1 extends f2 {

    /* renamed from: c */
    public final /* synthetic */ List f291160c;

    public h1(List list) {
        this.f291160c = list;
    }

    @Override // kk5.f2
    public l2 g(c2 key) {
        kotlin.jvm.internal.o.g(key, "key");
        if (!this.f291160c.contains(key)) {
            return null;
        }
        ti5.j jVarI = key.i();
        kotlin.jvm.internal.o.e(jVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return z2.l((ti5.e2) jVarI);
    }
}
