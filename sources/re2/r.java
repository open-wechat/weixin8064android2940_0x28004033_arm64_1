package re2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.x f344601d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f344602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(xd2.x xVar, s sVar) {
        super(0);
        this.f344601d = xVar;
        this.f344602e = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.x xVar = this.f344601d;
        if (xVar.f422778d != null) {
            s sVar = this.f344602e;
            d0 d0VarC = s.c(sVar, xVar);
            m2.j(sVar.f344606g, "updateStatus " + d0VarC, null);
            boolean z16 = d0VarC.f344576a;
            if (z16) {
                sVar.t(z16, d0VarC.f344577b, d0VarC.f344579d, d0VarC.f344580e);
            }
        }
        return f0.f319900a;
    }
}
