package cj2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f3;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class t0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f24173a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24174b;

    public t0(i1 i1Var, String str) {
        this.f24173a = i1Var;
        this.f24174b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        i1 i1Var = this.f24173a;
        if (i16 == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
            String str = i1Var.f24096c;
            StringBuilder sb6 = new StringBuilder("preloadRedDotFeed: preload successfully. source=");
            sb6.append(this.f24174b);
            sb6.append(", tabType=");
            int i17 = i1Var.f24094a;
            sb6.append(i17);
            sb6.append(", feedId=");
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
            m2.j(str, sb6.toString(), null);
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject2 != null) {
                bv4.m mVarC = bv4.n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((f3) mVarC).se(finderObject2, ((f3) bv4.n0.c(f3.class)).Jg(i17), null);
            }
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.J5).getValue()).p()).intValue() == 1) {
                i1Var.d("GetRedDotFeed");
            }
        }
        i1Var.f24115v.f24042a = false;
        return oh5.f0.f319900a;
    }
}
