package y62;

import com.tencent.mm.R;
import wq4.uy1;

/* loaded from: classes.dex */
public final class dk implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ nk f430468d;

    public dk(nk nkVar) {
        this.f430468d = nkVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        uy1 uy1Var = (uy1) obj;
        if (uy1Var != null) {
            nk nkVar = this.f430468d;
            boolean zC4 = nkVar.c4();
            com.tencent.mm.sdk.platformtools.m2.j(nkVar.f431342p, "receive bubble, hasLiked=" + zC4 + ", hasBubbleShowed = " + nkVar.G + ", data=" + ah0.b0.g(uy1Var), null);
            if (nkVar.G || zC4) {
                return;
            }
            nkVar.G = true;
            nkVar.W3(nkVar);
            nkVar.f4(1, Integer.valueOf(uy1Var.getInteger(2)));
            nkVar.g4(120, 1, null);
            String string = nkVar.B3().getString(R.string.m8a);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = nkVar.B3().getString(R.string.m8_);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            nkVar.X3(new u7(string, null, string2, Integer.valueOf(R.raw.finder_live_heart), 0, 0, 48, null));
            nkVar.U3(new hk(nkVar, uy1Var));
            Number numberValueOf = Integer.valueOf(uy1Var.getInteger(0));
            if (!(numberValueOf.intValue() > 0)) {
                numberValueOf = null;
            }
            if (numberValueOf == null) {
                numberValueOf = Long.valueOf(nkVar.f431344r);
            }
            nkVar.A = numberValueOf.longValue();
            nkVar.T3(new ik(nkVar, uy1Var));
            Integer numValueOf = Integer.valueOf(uy1Var.getInteger(1));
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            long jIntValue = numValueOf != null ? numValueOf.intValue() : nkVar.f431343q;
            kotlinx.coroutines.q2 q2Var = nkVar.f431350x;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            nkVar.f431350x = ld2.u.p(nkVar, null, null, new jk(jIntValue, nkVar, null), 3, null);
        }
    }
}
