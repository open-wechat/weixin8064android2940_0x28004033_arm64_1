package uk2;

import android.content.Context;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import md2.k4;
import org.json.JSONException;
import wq4.cz1;
import yc2.u3;
import zd2.c6;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f373621e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f373622f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(h1 h1Var, qd2.k0 k0Var, FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        super(2);
        this.f373620d = h1Var;
        this.f373621e = k0Var;
        this.f373622f = finderLiveShoppingCouponView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        cz1 cz1Var = (cz1) obj2;
        k4 k4Var = k4.f304092a;
        h1 h1Var = this.f373620d;
        Context context = h1Var.f373696d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.g3(context, false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.hc((yc2.p0) mVarC, u3.D, this.f373621e, zBooleanValue ? "0" : "1", null, 8, null);
        String string = cz1Var != null ? cz1Var.getString(2) : null;
        int integer = cz1Var != null ? cz1Var.getInteger(3) : 0;
        Integer numValueOf = cz1Var != null ? Integer.valueOf(cz1Var.getInteger(4)) : null;
        int integer2 = cz1Var != null ? cz1Var.getInteger(5) : 0;
        qd2.k0 k0Var = this.f373621e;
        k0Var.j(string, integer, numValueOf, integer2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "receive coupon success: " + k0Var, null);
        this.f373622f.c(k0Var, false, false);
        h1Var.Q();
        if (zBooleanValue) {
            Context context2 = h1Var.f373696d.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            k0Var.i(context2);
            h1Var.F();
            h1Var.M.Z(((c6) h1Var.f373698f.a(c6.class)).f443652o);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "receive coupon failed", null);
        }
        return oh5.f0.f319900a;
    }
}
