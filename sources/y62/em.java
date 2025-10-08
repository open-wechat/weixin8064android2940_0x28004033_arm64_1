package y62;

import wq4.dj1;

/* loaded from: classes3.dex */
public final class em extends qb2.y8 {

    /* renamed from: b */
    public final /* synthetic */ fm f430544b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em(fm fmVar, Class cls) {
        super(cls);
        this.f430544b = fmVar;
    }

    @Override // qb2.y8
    public void a(int i16, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j(this.f430544b.f430653m, "[polling] failed. retCode = " + i16 + ", errMsg = " + errMsg, null);
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        dj1 result = (dj1) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        fm fmVar = this.f430544b;
        com.tencent.mm.sdk.platformtools.m2.j(fmVar.f430653m, "info: " + ah0.b0.g(result), null);
        ((h62.t) fmVar.business(h62.t.class)).f259306n.postValue(result);
    }
}
