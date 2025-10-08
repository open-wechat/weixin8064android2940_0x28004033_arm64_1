package s72;

import wq4.i42;

/* loaded from: classes2.dex */
public final class s3 extends g6 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v3 f353309b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(v3 v3Var, Class cls) {
        super(cls);
        this.f353309b = v3Var;
    }

    @Override // s72.g6
    public void a(com.tencent.mm.protobuf.f fVar) {
        i42 result = (i42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingHotSaleController", "polling resp = " + ah0.b0.g(result), null);
        kotlinx.coroutines.flow.i2 i2Var = this.f353309b.f353422i;
        if (i2Var == null) {
            return;
        }
        ((kotlinx.coroutines.flow.g3) i2Var).i(result);
    }
}
