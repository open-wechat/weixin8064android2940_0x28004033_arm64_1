package hu4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import di5.p;
import h1.i;
import h1.k;
import h1.q0;
import j1.e1;
import j1.e4;
import j1.k3;
import j1.o;
import j1.y0;

/* loaded from: classes12.dex */
public abstract class h {
    public static final void a(p content, o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(content, "content");
        y0 y0Var = (y0) oVar;
        y0Var.V(419765489);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(content) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = e1.f275590a;
            i iVar = (i) y0Var.i(k.f257533a);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            q0.a(i.a(iVar, 0L, 0L, 0L, 0L, 0L, ct0.a.b(R.color.f35332c, context), 0L, 0L, 0L, 0L, 0L, 0L, false, 8159, null), null, null, content, y0Var, (i17 << 9) & 7168, 6);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new g(content, i16);
        }
    }
}
