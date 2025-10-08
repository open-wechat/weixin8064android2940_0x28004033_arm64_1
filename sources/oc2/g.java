package oc2;

import androidx.fragment.app.Fragment;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.plugin.rg0;
import d05.z;
import f74.k8;
import fe2.l5;
import gf5.kb0;
import gf5.vc0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import vj.h9;
import vj.i9;
import wd2.o6;
import wq4.su1;

/* loaded from: classes3.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb0 f317846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f317847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ su1 f317848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(kb0 kb0Var, k kVar, su1 su1Var) {
        super(0);
        this.f317846d = kb0Var;
        this.f317847e = kVar;
        this.f317848f = su1Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        m mVarC = n0.c(i9.class);
        o.f(mVarC, "getService(...)");
        kb0 tingItem = this.f317846d;
        o.f(tingItem, "$tingItem");
        vc0 vc0Var = vc0.TingScene_UnDefined;
        ((k8) ((i9) mVarC)).gc(tingItem, null, new x74.e(null, 0, 2200, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null));
        h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
        k kVar = this.f317847e;
        h9.d(h9VarKa, kVar.f111732d, false, this.f317846d, null, null, null, null, null, 248, null);
        rg0 rg0Var = kVar.f317856i;
        aj0.c cVar = rg0Var.f106920g;
        td2.c cVar2 = cVar instanceof td2.c ? (td2.c) cVar : null;
        if (cVar2 != null) {
            rg0Var.f108107x = true;
            Fragment uicFragment = cVar2.getUicFragment();
            if (uicFragment != null) {
                Fragment fragment = uicFragment.isAdded() ? uicFragment : null;
                if (fragment != null) {
                    ((o6) z.f207384a.b(fragment).a(o6.class)).I3();
                    l5 startUIC = cVar2.getStartUIC();
                    if (startUIC != null) {
                        startUIC.a0();
                    }
                }
            }
        }
        su1 su1Var = this.f317848f;
        boolean zB = qb2.q.b(su1Var);
        String string = su1Var.getString(9);
        if (string == null) {
            string = "";
        }
        k.w(kVar, 3, zB, string);
        return f0.f319900a;
    }
}
