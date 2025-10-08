package se2;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import qe2.z2;
import wq4.mm1;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f355012d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var) {
        super(1);
        this.f355012d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        tr1 tr1Var;
        tr1 it = (tr1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i0 i0Var = this.f355012d;
        xd2.x xVar = ((z2) i0Var.P0(z2.class)).f336339m;
        tr1 tr1Var2 = xVar != null ? xVar.f422778d : null;
        xd2.x xVar2 = ((z2) i0Var.P0(z2.class)).f336339m;
        Integer numValueOf = xVar2 != null ? Integer.valueOf(xVar2.f422775a) : null;
        String string = it.getString(0);
        String string2 = tr1Var2 != null ? tr1Var2.getString(0) : null;
        mm1 mm1Var = ((z2) i0Var.P0(z2.class)).f336341o;
        m2.j("FinderLiveLotteryVisitorCardPlugin", "computingAnimCallback,localStatus:" + numValueOf + ", callbakcId:" + string + ",localId:" + string2 + ",recordId:" + ((mm1Var == null || (tr1Var = (tr1) mm1Var.getCustom(1)) == null) ? null : tr1Var.getString(0)), null);
        if (numValueOf != null && numValueOf.intValue() == 2) {
            i0Var.x1(0);
            l1 l1Var = i0Var.D;
            if (l1Var != null) {
                if (tr1Var2 != null) {
                    it = tr1Var2;
                }
                l1Var.g(it);
            }
        }
        i0Var.t1(new d0(i0Var));
        return oh5.f0.f319900a;
    }
}
