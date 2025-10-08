package x72;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import kotlinx.coroutines.x0;
import nt0.kc;
import qb2.cd;
import qb2.fd;
import wq4.kp0;
import wq4.wj1;
import wq4.xn1;
import zd2.c6;

/* loaded from: classes3.dex */
public abstract class s {
    public static final void a(Context context, k0 k0Var, x0 scope, fd fdVar) {
        tb2.e buContext;
        String strA;
        String strI;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scope, "scope");
        if (k0Var == null || (buContext = k0Var.getBuContext()) == null) {
            return;
        }
        String str = (fdVar == null || (strI = fdVar.i()) == null) ? "" : strI;
        String str2 = (fdVar == null || (strA = fdVar.a()) == null) ? "" : strA;
        kp0 kp0Var = ((c6) buContext.a(c6.class)).W;
        if (kp0Var != null) {
            kotlinx.coroutines.l.d(scope, null, null, new o(buContext, context, k0Var, kp0Var, str2, str, null), 3, null);
        }
    }

    public static final void b(cd cdVar, Context context, k0 k0Var) {
        kotlin.jvm.internal.o.g(cdVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("FlashSaleInfoLocal", "open flash sale dialog", null);
        int iE = kc.e();
        int i16 = cdVar.f334244b;
        if (iE > i16) {
            m2.e("FlashSaleInfoLocal", "try open flash sale after expiration, currentTime = " + iE + ", expireTime = " + i16, null);
            return;
        }
        if (k0Var == null) {
            m2.j("FlashSaleInfoLocal", "plugin layout is null", null);
            return;
        }
        xn1 xn1Var = new xn1();
        xn1Var.set(1, i4.f235504a.a(6211));
        xn1Var.set(2, Long.valueOf(((zd2.x0) k0Var.business(zd2.x0.class)).f444313m));
        xn1Var.set(3, Long.valueOf(((zd2.x0) k0Var.business(zd2.x0.class)).f444317q.getLong(0)));
        xn1Var.set(4, ((zd2.x0) k0Var.business(zd2.x0.class)).f444321u);
        wj1 wj1Var = cdVar.f334246d;
        xn1Var.set(5, Long.valueOf(wj1Var != null ? wj1Var.getLong(0) : 0L));
        xn1Var.set(11, 1);
        xn1Var.d().j().K(new r(context, cdVar, k0Var));
    }
}
