package hu1;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import nt0.s9;
import r53.i3;
import rg0.j1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public final class f0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f265208d;

    public f0(h0 h0Var) {
        this.f265208d = h0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        boolean zE;
        boolean zB;
        uo4.a aVarAa;
        h0 h0Var = this.f265208d;
        boolean z16 = false;
        if (x8.K0(h0Var.f383253c)) {
            m2.s(h0Var.f265212j, "userName is null", null);
            zE = false;
            zB = false;
        } else {
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(h0Var.f383253c, h0Var.f383257g);
            zB = s9.B(i8VarH2);
            zE = s9.e(i8VarH2);
        }
        m2.j(h0Var.f265212j, "isShareSaveForbidden:%s, forbiddenAllOp: %s", Boolean.valueOf(zB), Boolean.valueOf(zE));
        if (!zE) {
            if (!h0Var.f265211i.N1()) {
                h0Var.getClass();
                g4Var.a(0, R.string.f45817dc);
            }
            if (!zB) {
                g4Var.a(h0Var.f265213k, R.string.i29);
            }
            qt1.s sVar = (qt1.s) n0.c(qt1.s.class);
            if (sVar != null && (aVarAa = ((gz.g) sVar).aa()) != null) {
                if (((cu1.h) aVarAa).H(h0Var.f265211i)) {
                    z16 = true;
                }
            }
            if (z16 && (x8.K0(h0Var.f383255e) || !d3.F3(h0Var.f383255e))) {
                g4Var.a(h0Var.f265214l, R.string.bxa);
            }
        }
        g4Var.a(h0Var.f265215m, R.string.bw_);
    }
}
