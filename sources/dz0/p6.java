package dz0;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class p6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pp2.e5 f217324a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f217325b;

    public p6(pp2.e5 e5Var, long j16) {
        this.f217324a = e5Var;
        this.f217325b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        pp2.e5 e5Var = this.f217324a;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 1), cl2.j.f24700l);
                if (e5Var != null) {
                    e5Var.a(finderObject, fVar.f66520a, fVar.f66521b);
                }
            }
        } else if (e5Var != null) {
            e5Var.a(null, fVar.f66520a, fVar.f66521b);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObject " + this.f217325b + ", finish", null);
        return oh5.f0.f319900a;
    }
}
