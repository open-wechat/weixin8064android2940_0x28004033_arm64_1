package com.tencent.mm.plugin.game.luggage;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.o7;
import nt0.b2;
import nt0.w1;

/* loaded from: classes.dex */
public class a0 implements oq4.k {
    public static boolean f() {
        if (a3.q()) {
            return (w1.k() & 8388608) == 8388608;
        }
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, null, z.class);
        if (iPCBoolean == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        if (!b2.X() || !str.equals(LuggageGameWebViewUI.class.getName()) || !f()) {
            return false;
        }
        m2.j("MicroMsg.LuggageGameInterceptor", "intercept!", null);
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        y yVar = new y(this, context, intent);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 8388608L, null, yVar, 3);
        return true;
    }
}
