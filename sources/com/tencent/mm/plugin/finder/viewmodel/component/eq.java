package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import wq4.fz3;

/* loaded from: classes6.dex */
public final class eq implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f126254d;

    /* renamed from: e */
    public final /* synthetic */ cq f126255e;

    /* renamed from: f */
    public final /* synthetic */ nq f126256f;

    public eq(LinkedList linkedList, cq cqVar, nq nqVar) {
        this.f126254d = linkedList;
        this.f126255e = cqVar;
        this.f126256f = nqVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderJumpInfo finderJumpInfo;
        String string;
        fz3 fz3Var = (fz3) ph5.n0.Y(this.f126254d, i16);
        StringBuilder sb6 = new StringBuilder("select encash, index:");
        sb6.append(i16);
        sb6.append(", bizEncashItem:");
        sb6.append(fz3Var != null ? Integer.valueOf(fz3Var.getInteger(0)) : null);
        sb6.append(", ");
        sb6.append(fz3Var != null ? fz3Var.getString(1) : null);
        sb6.append(", encash_intercept_jump_info:");
        sb6.append(fz3Var != null ? (FinderJumpInfo) fz3Var.getCustom(4) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveIncomeListUIC", sb6.toString(), null);
        boolean z16 = fz3Var != null && fz3Var.getInteger(0) == 1;
        cq cqVar = this.f126255e;
        if (z16) {
            finderJumpInfo = (FinderJumpInfo) fz3Var.getCustom(4);
            if (finderJumpInfo == null) {
                finderJumpInfo = cqVar.f126015m;
            }
        } else {
            finderJumpInfo = fz3Var != null ? (FinderJumpInfo) fz3Var.getCustom(4) : null;
        }
        af4.i iVar = (af4.i) rg0.j1.s(af4.i.class);
        nq nqVar = this.f126256f;
        Activity context = nqVar.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        af4.q qVar = new af4.q();
        qVar.f2929a = cqVar.f126009d.getInteger(1);
        qVar.f2930b = fz3Var != null ? fz3Var.getLong(2) : 0L;
        qVar.f2931c = cqVar.f126011f;
        qVar.f2932d = cqVar.f126012g;
        qVar.f2933e = finderJumpInfo;
        qVar.f2934f = cqVar.f126016n;
        qVar.f2935g = fz3Var != null ? fz3Var.getInteger(0) : 0;
        qVar.f2936h = fz3Var != null ? fz3Var.getString(1) : null;
        if (fz3Var == null || (string = fz3Var.getString(3)) == null) {
            string = "";
        }
        qVar.f2937i = string;
        ((df4.y) iVar).g(mMActivity, qVar, new WeakReference(nqVar));
    }
}
