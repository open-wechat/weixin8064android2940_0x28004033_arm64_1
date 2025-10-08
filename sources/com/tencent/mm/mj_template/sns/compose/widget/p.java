package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class p {
    public static final void a(float f16, q arguments, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(arguments, "arguments");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(763558073);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.b(f16) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(arguments) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            y0Var.U(-1695544050);
            Object objY = y0Var.y();
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = j1.r4.c(Boolean.FALSE, null, 2, null);
                y0Var.g0(objY);
            }
            j1.u2 u2Var = (j1.u2) objY;
            y0Var.o(false);
            if (!((Boolean) u2Var.getValue()).booleanValue() && arguments.f66080e) {
                u2Var.setValue(Boolean.TRUE);
            }
            y0Var.U(-1695543796);
            boolean zE = y0Var.e(arguments) | y0Var.e(u2Var);
            Object objY2 = y0Var.y();
            if (zE || objY2 == obj2) {
                objY2 = new c(arguments, u2Var);
                y0Var.g0(objY2);
            }
            di5.l lVar = (di5.l) objY2;
            y0Var.o(false);
            boolean z16 = arguments.f66080e;
            int i18 = arguments.f66081f;
            di5.l lVar2 = arguments.f66082g;
            di5.l lVar3 = arguments.f66084i;
            di5.p contentCompose = arguments.f66076a;
            kotlin.jvm.internal.o.g(contentCompose, "contentCompose");
            di5.a targetHeightPxOnOpenGetter = arguments.f66077b;
            kotlin.jvm.internal.o.g(targetHeightPxOnOpenGetter, "targetHeightPxOnOpenGetter");
            di5.a targetHeightPxOnCloseGetter = arguments.f66078c;
            kotlin.jvm.internal.o.g(targetHeightPxOnCloseGetter, "targetHeightPxOnCloseGetter");
            di5.a availableScreenHeightPxGetter = arguments.f66079d;
            kotlin.jvm.internal.o.g(availableScreenHeightPxGetter, "availableScreenHeightPxGetter");
            v0.g0 customEasing = arguments.f66085j;
            kotlin.jvm.internal.o.g(customEasing, "customEasing");
            q qVar = new q(contentCompose, targetHeightPxOnOpenGetter, targetHeightPxOnCloseGetter, availableScreenHeightPxGetter, z16, i18, lVar2, lVar, lVar3, customEasing);
            if (((Boolean) u2Var.getValue()).booleanValue()) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                hs0.d.a(f16, ct0.a.b(R.color.d, context), q1.i.b(y0Var, 2047652825, true, new a(qVar)), y0Var, (i17 & 14) | 384, 0);
            }
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new b(f16, arguments, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(java.lang.String r46, java.lang.String r47, java.lang.String r48, boolean r49, di5.a r50, di5.a r51, j1.o r52, int r53, int r54) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.p.b(java.lang.String, java.lang.String, java.lang.String, boolean, di5.a, di5.a, j1.o, int, int):void");
    }

    public static final void c(q qVar, j1.o oVar, int i16) {
        int i17;
        float fIntValue;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1762527435);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(qVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            y0Var.U(-759441721);
            Object objY = y0Var.y();
            int i18 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = j1.r4.c(Boolean.FALSE, null, 2, null);
                y0Var.g0(objY);
            }
            j1.u2 u2Var = (j1.u2) objY;
            y0Var.o(false);
            y0Var.U(-759441662);
            Object objY2 = y0Var.y();
            if (objY2 == obj2) {
                objY2 = j1.r4.c(0, null, 2, null);
                y0Var.g0(objY2);
            }
            j1.u2 u2Var2 = (j1.u2) objY2;
            y0Var.o(false);
            y0Var.U(-759441600);
            Object objY3 = y0Var.y();
            if (objY3 == obj2) {
                objY3 = j1.r4.c(-1, null, 2, null);
                y0Var.g0(objY3);
            }
            j1.u2 u2Var3 = (j1.u2) objY3;
            y0Var.o(false);
            boolean z16 = qVar.f66080e;
            if (((Number) u2Var2.getValue()).intValue() != Integer.MAX_VALUE) {
                y0Var.U(-759441425);
                y0Var.o(false);
                fIntValue = ((Number) u2Var2.getValue()).intValue();
            } else if (z16) {
                y0Var.U(-759441366);
                fIntValue = ((Number) qVar.f66077b.invoke()).intValue() / ((i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e)).getDensity();
                y0Var.o(false);
            } else {
                y0Var.U(-759441292);
                fIntValue = ((Number) qVar.f66078c.invoke()).intValue() / ((i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e)).getDensity();
                y0Var.o(false);
            }
            if (((Boolean) u2Var.getValue()).booleanValue() != z16) {
                di5.l lVar = qVar.f66082g;
                if (lVar != null) {
                    lVar.invoke(Boolean.valueOf(z16));
                }
                u2Var.setValue(Boolean.valueOf(z16));
            }
            v0.u2 u2VarD = v0.p.d(qVar.f66081f, 0, qVar.f66085j, 2, null);
            y0Var.U(-759440843);
            boolean zE = y0Var.e(qVar) | y0Var.f(z16);
            Object objY4 = y0Var.y();
            if (zE || objY4 == obj2) {
                objY4 = new j(qVar, z16);
                y0Var.g0(objY4);
            }
            y0Var.o(false);
            j1.d5 d5VarA = v0.i.a(fIntValue, u2VarD, (di5.l) objY4, y0Var, 0, 0);
            int i19 = v1.t.f377779a1;
            v1.t tVarG = z0.a3.g(v1.p.f377778d, ((i3.h) ((v0.q) d5VarA).getValue()).f266497d);
            y0Var.U(-759440634);
            boolean zE2 = y0Var.e(u2Var3) | y0Var.e(qVar);
            Object objY5 = y0Var.y();
            if (zE2 || objY5 == obj2) {
                objY5 = new d(qVar, u2Var3);
                y0Var.g0(objY5);
            }
            y0Var.o(false);
            v1.t tVarA = o2.f1.a(tVarG, (di5.l) objY5);
            y0Var.U(-759440074);
            boolean zE3 = y0Var.e(qVar);
            Object objY6 = y0Var.y();
            if (zE3 || objY6 == obj2) {
                objY6 = new g(qVar);
                y0Var.g0(objY6);
            }
            y0Var.o(false);
            o2.d2.b(tVarA, (di5.p) objY6, y0Var, 0, 0);
            y0Var.U(-759439624);
            boolean zE4 = y0Var.e(u2Var2);
            Object objY7 = y0Var.y();
            if (zE4 || objY7 == obj2) {
                objY7 = new h(u2Var2, null);
                y0Var.g0(objY7);
            }
            y0Var.o(false);
            j1.c2.c(u2Var2, (di5.p) objY7, y0Var, 70);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new i(qVar, i16);
        }
    }
}
