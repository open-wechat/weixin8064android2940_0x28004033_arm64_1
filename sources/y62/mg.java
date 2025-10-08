package y62;

/* loaded from: classes3.dex */
public final class mg implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sg f431266a;

    public mg(sg sgVar) {
        this.f431266a = sgVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        sg sgVar = this.f431266a;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(sgVar.f431695m, "ljd do CgiAudienceSendCommentToReserveGame success", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e(sgVar.f431695m, "ljd do CgiAudienceSendCommentToReserveGame fail errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        }
        return oh5.f0.f319900a;
    }
}
