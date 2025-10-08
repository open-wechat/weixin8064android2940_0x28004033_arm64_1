package c0;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.activity.i;
import androidx.activity.j;
import androidx.compose.ui.platform.a1;
import androidx.lifecycle.y;
import j1.c2;
import j1.d5;
import j1.e4;
import j1.g3;
import j1.k3;
import j1.n;
import j1.o;
import j1.r4;
import j1.y0;

/* loaded from: classes12.dex */
public abstract class f {
    public static final void a(boolean z16, di5.a onBack, o oVar, int i16, int i17) {
        int i18;
        kotlin.jvm.internal.o.g(onBack, "onBack");
        y0 y0Var = (y0) oVar;
        y0Var.V(-971160336);
        int i19 = i17 & 1;
        if (i19 != 0) {
            i18 = i16 | 6;
        } else if ((i16 & 14) == 0) {
            i18 = (y0Var.f(z16) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        if ((i17 & 2) != 0) {
            i18 |= 48;
        } else if ((i16 & 112) == 0) {
            i18 |= y0Var.e(onBack) ? 32 : 16;
        }
        if (((i18 & 91) ^ 18) == 0 && y0Var.v()) {
            y0Var.O();
        } else {
            if (i19 != 0) {
                z16 = true;
            }
            d5 d5VarE = r4.e(onBack, y0Var, (i18 >> 3) & 14);
            y0Var.U(-3687241);
            Object objY = y0Var.y();
            int i26 = o.f275753a;
            Object obj = n.f275719a;
            if (objY == obj) {
                objY = new e(d5VarE, z16);
                y0Var.g0(objY);
            }
            y0Var.o(false);
            e eVar = (e) objY;
            Boolean boolValueOf = Boolean.valueOf(z16);
            y0Var.U(-3686552);
            boolean zE = y0Var.e(boolValueOf) | y0Var.e(eVar);
            Object objY2 = y0Var.y();
            if (zE || objY2 == obj) {
                objY2 = new a(eVar, z16);
                y0Var.g0(objY2);
            }
            y0Var.o(false);
            c2.g((di5.a) objY2, y0Var, 0);
            g3 g3Var = h.f18931a;
            y0Var.U(1680121376);
            j jVar = (j) y0Var.i(h.f18931a);
            if (jVar == null) {
                Object baseContext = (Context) y0Var.i(a1.f6187b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else {
                        if (baseContext instanceof j) {
                            break;
                        }
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.o.f(baseContext, "innerContext.baseContext");
                    }
                }
                jVar = (j) baseContext;
            }
            y0Var.o(false);
            if (jVar == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            i onBackPressedDispatcher = jVar.getOnBackPressedDispatcher();
            kotlin.jvm.internal.o.f(onBackPressedDispatcher, "checkNotNull(LocalOnBack\u2026}.onBackPressedDispatcher");
            y yVar = (y) y0Var.i(a1.f6189d);
            c2.b(yVar, onBackPressedDispatcher, new c(onBackPressedDispatcher, yVar, eVar), y0Var, 72);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new d(z16, onBack, i16, i17);
    }
}
