package c72;

import qb2.y8;
import wq4.d52;
import wq4.m22;
import wq4.n22;

/* loaded from: classes3.dex */
public final class s extends y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f20155b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, Class cls) {
        super(cls);
        this.f20155b = xVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        d52 result = (d52) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        if ((result.getInteger(0) & 2) > 0) {
            x xVar = this.f20155b;
            com.tencent.mm.sdk.platformtools.m2.j(xVar.f20174m, "#polling success MMFinderLiveesourceLoadFlag_Sticker,resource_load_flag:" + result.getInteger(0), null);
            h62.g gVar = (h62.g) xVar.business(h62.g.class);
            m22 m22Var = (m22) result.getCustom(2);
            synchronized (gVar) {
                if (m22Var != null) {
                    gVar.I3();
                    gVar.K3(m22Var);
                } else {
                    gVar.K3(m22Var);
                }
            }
            h62.g gVar2 = (h62.g) xVar.business(h62.g.class);
            n22 n22Var = (n22) result.getCustom(3);
            synchronized (gVar2) {
                if (n22Var != null) {
                    gVar2.I3();
                    gVar2.L3(n22Var);
                } else {
                    gVar2.L3(n22Var);
                }
            }
        }
    }
}
