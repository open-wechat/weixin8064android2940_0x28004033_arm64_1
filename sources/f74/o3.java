package f74;

import gf5.jb0;
import gf5.mc0;

/* loaded from: classes9.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f226883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(di5.l lVar) {
        super(1);
        this.f226883d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jb0 result = (jb0) obj;
        kotlin.jvm.internal.o.g(result, "result");
        r3 r3Var = r3.f226935a;
        boolean[] zArr = result.f241292n;
        mc0 mc0Var = zArr[4] ? result.f241288g : new mc0();
        kotlin.jvm.internal.o.f(mc0Var, "getPlayerBackgroundColor(...)");
        int iB = r3.b(r3Var, mc0Var);
        mc0 mc0Var2 = zArr[5] ? result.f241289h : new mc0();
        kotlin.jvm.internal.o.f(mc0Var2, "getMinibarColor(...)");
        int iB2 = r3.b(r3Var, mc0Var2);
        mc0 mc0Var3 = zArr[6] ? result.f241290i : new mc0();
        kotlin.jvm.internal.o.f(mc0Var3, "getLinkColor(...)");
        this.f226883d.invoke(new qa0.z(iB, iB2, r3.b(r3Var, mc0Var3)));
        return oh5.f0.f319900a;
    }
}
