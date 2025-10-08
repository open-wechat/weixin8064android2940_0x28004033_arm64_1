package kb2;

import android.view.ViewGroup;
import kotlinx.coroutines.p1;
import oh5.f0;
import qb2.dd;
import qb2.e4;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b0 f288095d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f288096e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, ViewGroup viewGroup) {
        super(1);
        this.f288095d = b0Var;
        this.f288096e = viewGroup;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dd ddVarV0;
        lb2.t it = (lb2.t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = it instanceof lb2.b;
        b0 b0Var = this.f288095d;
        xd2.z zVar = it.f297387a;
        if (z16) {
            b0Var.getClass();
            ld2.u.n(b0Var, p1.f293216c, null, new v(b0Var, true, zVar, null), 2, null);
        } else if ((it instanceof lb2.a) && (ddVarV0 = b0Var.V0()) != null) {
            String str = zVar.f422786c;
            if (str == null) {
                str = "";
            }
            ((e4) ddVarV0).e0(str, true, new z(b0Var, this.f288096e, it));
        }
        return f0.f319900a;
    }
}
