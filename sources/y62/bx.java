package y62;

import wq4.e42;

/* loaded from: classes3.dex */
public final class bx extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ gx f430335b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(gx gxVar, Class cls) {
        super(cls);
        this.f430335b = gxVar;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f430335b.f430778m, "[polling] failed. retCode = " + i16 + ", errMsg = " + errMsg, null);
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        e42 result = (e42) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        gx gxVar = this.f430335b;
        com.tencent.mm.sdk.platformtools.m2.j(gxVar.f430778m, "onPollingSuccess info: " + ah0.b0.g(result), null);
        gxVar.f430780o.postValue(result);
    }
}
