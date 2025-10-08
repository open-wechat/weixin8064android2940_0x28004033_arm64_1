package qb2;

import wq4.bg1;

/* loaded from: classes3.dex */
public final class z1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rb2.d0 f335179a;

    public z1(rb2.d0 d0Var) {
        this.f335179a = d0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        this.f335179a.a(i16, i17, str, (bg1) resp);
        return oh5.f0.f319900a;
    }
}
