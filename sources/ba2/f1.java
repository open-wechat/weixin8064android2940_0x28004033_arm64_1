package ba2;

import i72.b2;
import i72.y2;
import qb2.h4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j1 f13755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(j1 j1Var) {
        super(0);
        this.f13755d = j1Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f13755d;
        y2 y2Var = (y2) j1Var.f13769h.getController(y2.class);
        if (y2Var != null) {
            e1 e1Var = new e1(j1Var);
            h4 h4Var = ((d4) y2Var.business(d4.class)).Y;
            if (h4Var != null) {
                ld2.u.d(y2Var, null, null, new b2(y2Var, h4Var, e1Var, null), 3, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
