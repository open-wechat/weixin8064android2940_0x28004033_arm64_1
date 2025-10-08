package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.v9;
import com.tencent.mm.storage.x9;
import com.tencent.mm.ui.tools.q3;
import nt0.b2;
import r53.i3;

/* loaded from: classes.dex */
public final class x0 {
    public x0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(d3 d3Var, String str) {
        rz0.a aVarG;
        if (str == null || d3Var == null || q3.g(str) > a3.f181964e.getInteger(R.integer.a0)) {
            return false;
        }
        if (d3Var.u2()) {
            int source = d3Var.getSource();
            if ((source == 10 || source == 11 || source == 13) && (aVarG = nz0.k.aa().g(d3Var.h1())) != null && !x8.K0(aVarG.h())) {
                if (x8.K0(str)) {
                    aVarG.f350862q |= 1;
                } else {
                    aVarG.f350862q &= -2;
                }
                rz0.b bVarAa = nz0.k.aa();
                if (bVarAa != null) {
                    bVarAa.i(aVarG.e(), aVarG);
                }
            }
            v9 v9VarG0 = ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).G0(d3Var.h1());
            if ((v9VarG0 == null || x8.K0(v9VarG0.field_encryptUsername)) && !x8.K0(d3Var.Q0())) {
                v9VarG0 = ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).G0(d3Var.Q0());
            }
            if (v9VarG0 != null && !x8.K0(v9VarG0.field_encryptUsername)) {
                ((x9) ((u1) ((i3) rg0.j1.s(i3.class))).Ra()).x0(v9VarG0.field_encryptUsername);
            }
            m2.j("MicroMsg.ModRemarkUI", "username %s operationSetRemark %s", d3Var.h1(), str);
            b2.n0(d3Var, str);
        } else {
            d3Var.y1(str);
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3Var);
        }
        return true;
    }
}
