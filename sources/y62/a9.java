package y62;

import wq4.s32;

/* loaded from: classes3.dex */
public final class a9 extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ b9 f430214b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(b9 b9Var, Class cls) {
        super(cls);
        this.f430214b = b9Var;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        s32 result = (s32) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j(this.f430214b.f430283m, "received ai assistant polling result = " + ah0.b0.g(result), null);
        b9 b9Var = this.f430214b;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        ld2.u.p(b9Var, kotlinx.coroutines.internal.b0.f293133a, null, new z8(b9Var, result, null), 2, null);
    }
}
