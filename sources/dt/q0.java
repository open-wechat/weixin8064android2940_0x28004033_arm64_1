package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* loaded from: classes7.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f215900d = new q0();

    public q0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View v16 = (View) obj;
        rs.b item = (rs.b) obj2;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        xn4.a aVarZ = item.f348870e.z();
        if (aVarZ != null) {
            Intent intent = new Intent();
            String strM = aVarZ.m();
            if (!(!wk5.n0.K(strM))) {
                strM = null;
            }
            if (strM != null) {
                intent.putExtra("KEY_SHARE_TYPE", 4);
                bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
                Context context = v16.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((v00.s) nVar).fa(context, intent, strM);
            }
        }
        return oh5.f0.f319900a;
    }
}
