package ko2;

import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.cz1;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f292706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveShoppingCouponView f292707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f292708f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ym2 f292709g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rv1 f292710h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(qd2.k0 k0Var, FinderLiveShoppingCouponView finderLiveShoppingCouponView, e0 e0Var, ym2 ym2Var, rv1 rv1Var) {
        super(3);
        this.f292706d = k0Var;
        this.f292707e = finderLiveShoppingCouponView;
        this.f292708f = e0Var;
        this.f292709g = ym2Var;
        this.f292710h = rv1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String errString = (String) obj2;
        cz1 cz1Var = (cz1) obj3;
        kotlin.jvm.internal.o.g(errString, "errString");
        StringBuilder sb6 = new StringBuilder("#runCgiFinderLiveReceiveCoupon isSuccess=");
        sb6.append(zBooleanValue);
        sb6.append(" errString=");
        sb6.append(errString);
        sb6.append(" wording=");
        sb6.append(cz1Var != null ? cz1Var.getString(2) : null);
        sb6.append(" coupon_status=");
        sb6.append(cz1Var != null ? Integer.valueOf(cz1Var.getInteger(3)) : null);
        sb6.append(" style=");
        sb6.append(cz1Var != null ? Integer.valueOf(cz1Var.getInteger(5)) : null);
        m2.j("FinderLiveNoticeBigCardWidget", sb6.toString(), null);
        if (zBooleanValue) {
            String string = cz1Var != null ? cz1Var.getString(2) : null;
            int integer = cz1Var != null ? cz1Var.getInteger(3) : 0;
            Integer numValueOf = cz1Var != null ? Integer.valueOf(cz1Var.getInteger(4)) : null;
            int integer2 = cz1Var != null ? cz1Var.getInteger(5) : 0;
            qd2.k0 k0Var = this.f292706d;
            k0Var.j(string, integer, numValueOf, integer2);
            this.f292707e.c(k0Var, false, false);
            e0 e0Var = this.f292708f;
            int i16 = e0Var.f292599h;
            ym2 ym2Var = this.f292709g;
            if (i16 != -1) {
                md2.f fVar = md2.f.f304023a;
                String string2 = ym2Var.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = this.f292710h.getString(4);
                fVar.b(string2, string3 != null ? string3 : "", e0Var.f292599h);
            }
            di5.l lVar = e0Var.F;
            if (lVar != null) {
                lVar.invoke(ym2Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
