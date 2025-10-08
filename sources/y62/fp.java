package y62;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Set;
import wq4.wz0;

/* loaded from: classes3.dex */
public final class fp extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f430660e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.h f430661f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.r4 f430662g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp(er erVar, Set set, qb2.h hVar, com.tencent.mm.sdk.platformtools.r4 r4Var) {
        super(1);
        this.f430659d = erVar;
        this.f430660e = set;
        this.f430661f = hVar;
        this.f430662g = r4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject finderObject;
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(result, "result");
        int i16 = result.f66520a;
        if (((i16 == 0 && result.f66521b == 0) || j42.o.b(i16, result.f66521b)) && (finderObject = (FinderObject) ((wz0) result.f66523d).getCustom(2)) != null) {
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "showtips after commentDetail", null);
            er.U3(this.f430659d, this.f430660e, this.f430661f, this.f430662g, finderObject);
        }
        return oh5.f0.f319900a;
    }
}
