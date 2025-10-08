package od2;

import org.json.JSONException;

/* loaded from: classes3.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f318724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(f6 f6Var) {
        super(1);
        this.f318724d = f6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        md2.k4 k4Var = md2.k4.f304092a;
        f6 f6Var = this.f318724d;
        String strI0 = k4Var.i0(f6Var.f318136e);
        String str = f6Var.W;
        p0Var.Ke(6, strI0, Integer.valueOf(iIntValue), f6Var.V, str);
        return oh5.f0.f319900a;
    }
}
