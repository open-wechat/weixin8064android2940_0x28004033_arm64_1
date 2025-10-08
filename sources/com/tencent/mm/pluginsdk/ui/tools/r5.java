package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;
import com.tencent.mm.plugin.handoff.model.HandOffFile;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class r5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ w5 f181408d;

    public r5(w5 w5Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f181408d = w5Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        w5 w5Var = this.f181408d;
        o3 o3Var = w5Var.f181485b;
        boolean z16 = o3Var.f181368q;
        MMActivity mMActivity = w5Var.f181484a;
        if (!z16) {
            i5[] i5VarArr = i5.f181264e;
            g4Var.h(0, mMActivity.getString(R.string.hof), R.raw.icons_filled_share, mMActivity.getResources().getColor(R.color.m));
        }
        boolean zGa = ((com.tencent.mm.plugin.multitask.i1) bv4.n0.c(com.tencent.mm.plugin.multitask.i1.class)).ga();
        boolean z17 = o3Var.f181363l;
        if (zGa && z17) {
            i5[] i5VarArr2 = i5.f181264e;
            com.tencent.mm.plugin.multitask.s0 s0Var = com.tencent.mm.plugin.multitask.s0.f141690a;
            b93.v vVar = o3Var.f181352a;
            g4Var.h(8, s0Var.f(mMActivity, vVar.f13397a), s0Var.e(vVar.f13397a), mMActivity.getResources().getColor(R.color.agk));
        }
        if (w5Var.f181487d != null) {
            i5[] i5VarArr3 = i5.f181264e;
            g4Var.h(1, mMActivity.getString(R.string.ho_), R.raw.bottomsheet_icon_fav, 0);
        }
        oh5.g gVar = w5Var.f181494k;
        if (!((Boolean) ((oh5.n) gVar).getValue()).booleanValue() && o3Var.f181366o) {
            i5[] i5VarArr4 = i5.f181264e;
            g4Var.h(2, mMActivity.getString(R.string.o2z), R.drawable.icon_qqbrowser, 0);
        }
        if (z17 && !o3Var.f181367p && !((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            i5[] i5VarArr5 = i5.f181264e;
            g4Var.h(6, mMActivity.getString(R.string.hoc), R.raw.icons_filled_otherapp, mMActivity.getResources().getColor(R.color.g));
        }
        if (((mx2.i) bv4.n0.c(mx2.i.class)).of() && o3Var.f181354c != null) {
            HandOffFile.Companion.getClass();
            if (AbsHandOffFile.Companion.a(o3Var.f181355d)) {
                i5[] i5VarArr6 = i5.f181264e;
                g4Var.h(3, mMActivity.getString(R.string.cff), R.raw.icons_outlined_colorful_handoff, 0);
            }
        }
        if (!o3Var.f181360i || ((Boolean) ((oh5.n) gVar).getValue()).booleanValue()) {
            return;
        }
        i5[] i5VarArr7 = i5.f181264e;
        g4Var.h(4, mMActivity.getString(R.string.cfg), R.raw.icons_filled_colorful_other_device, 0);
    }
}
