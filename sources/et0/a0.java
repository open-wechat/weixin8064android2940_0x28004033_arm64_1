package et0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h3;
import j1.k3;
import j1.n1;
import j1.y0;
import w0.v1;

/* loaded from: classes12.dex */
public abstract class a0 {
    public static final void a(di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(content, "content");
        y0 y0Var = (y0) oVar;
        y0Var.V(1209355651);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(content) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = e1.f275590a;
            g3 g3Var = v1.f388074a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            n1.a(new h3[]{g3Var.b(i1.x.a(false, 0.0f, ct0.a.b(R.color.BW_0_Alpha_0_1, context), y0Var, 0, 3))}, q1.i.b(y0Var, 469869123, true, new y(content)), y0Var, 56);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new z(content, i16);
        }
    }
}
