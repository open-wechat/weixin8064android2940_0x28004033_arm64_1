package s65;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class s1 {
    public static final void a(di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(content, "content");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1752783065);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(content) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            h1.i iVar = (h1.i) y0Var.i(h1.k.f257533a);
            int i18 = yo.o.f438023a ? R.color.f35330a : R.color.f35353u;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h1.q0.a(h1.i.a(iVar, 0L, 0L, 0L, 0L, 0L, ct0.a.b(i18, context), 0L, 0L, 0L, 0L, 0L, 0L, false, 8159, null), null, null, content, y0Var, (i17 << 9) & 7168, 6);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new r1(content, i16);
        }
    }
}
