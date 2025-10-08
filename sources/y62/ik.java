package y62;

import wq4.i47;
import wq4.uy1;

/* loaded from: classes.dex */
public final class ik extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nk f430915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uy1 f430916e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik(nk nkVar, uy1 uy1Var) {
        super(0);
        this.f430915d = nkVar;
        this.f430916e = uy1Var;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        nk nkVar = this.f430915d;
        if (jCurrentTimeMillis - nkVar.f431346t < nkVar.f431345s) {
            com.tencent.mm.sdk.platformtools.m2.j(nkVar.f431342p, "can not double click", null);
            nkVar.f431346t = System.currentTimeMillis();
        } else {
            nkVar.g4(121, 10, Integer.valueOf(!nkVar.c4() ? 1 : 2));
            nkVar.f431346t = System.currentTimeMillis();
            boolean zC4 = nkVar.c4();
            i47 i47Var = i47.MMFinderLiveLikeSource_RealnameLikeBubble;
            uy1 uy1Var = this.f430916e;
            if (zC4) {
                nkVar.f4(8, Integer.valueOf(uy1Var.getInteger(2)));
                nkVar.e4(false, i47Var, false);
            } else {
                nkVar.f4(2, Integer.valueOf(uy1Var.getInteger(2)));
                nkVar.e4(true, i47Var, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
