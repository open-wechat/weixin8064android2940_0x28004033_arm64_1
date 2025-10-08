package d01;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import lv0.b0;
import nt0.w1;
import r53.i3;
import rg0.j1;
import s53.h0;
import vr.v1;
import wq4.pw2;

/* loaded from: classes4.dex */
public abstract class j {
    public static String a(Context context) {
        return context == null ? a0.f181956k ? a3.f181960a.getString(R.string.i7d) : a3.f181960a.getString(R.string.i7c) : a0.f181956k ? context.getString(R.string.i7d) : context.getString(R.string.i7c);
    }

    public static void b(boolean z16, boolean z17) {
        if (j1.a()) {
            int iP = w1.p();
            j1.u().d().w(40, Integer.valueOf(z16 ? iP | 16384 : iP & (-16385)));
            if (z17) {
                pw2 pw2Var = new pw2();
                pw2Var.f407714d = 28;
                pw2Var.f407715e = z16 ? 1 : 2;
                ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var));
                ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).Ca();
            }
        }
    }
}
