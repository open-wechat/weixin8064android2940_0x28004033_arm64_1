package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.ic2;

/* loaded from: classes2.dex */
public final class b30 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f125813d;

    public b30(t40 t40Var) {
        this.f125813d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderJumpInfo finderJumpInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f125813d;
        t40Var.I3();
        ic2 ic2Var = t40Var.f127840e;
        int integer = ic2Var != null ? ic2Var.getInteger(12) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_LIVE_TOTAL_COUNT_INT, 0);
        ic2 ic2Var2 = t40Var.f127840e;
        int integer2 = ic2Var2 != null ? ic2Var2.getInteger(29) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_MEMBER_TOTAL_COUNT_INT, 0);
        ic2 ic2Var3 = t40Var.f127840e;
        int integer3 = ic2Var3 != null ? ic2Var3.getInteger(33) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_COURSE_TOTAL_COUNT_INT, 0);
        ic2 ic2Var4 = t40Var.f127840e;
        int integer4 = ic2Var4 != null ? ic2Var4.getInteger(35) : rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_PURCHASE_COLLECTION_TOTAL_COUNT_INT, 0);
        ic2 ic2Var5 = t40Var.f127840e;
        int integer5 = ic2Var5 != null ? ic2Var5.getInteger(36) : t40.f127836q1;
        Intent intent = new Intent();
        ic2 ic2Var6 = t40Var.f127840e;
        if (ic2Var6 == null || (finderJumpInfo = (FinderJumpInfo) ic2Var6.getCustom(37)) == null) {
            finderJumpInfo = t40.f127835p1;
        }
        if (finderJumpInfo != null) {
            intent.putExtra("KEY_PURCHASE_PAY_MIC_COURSE_JUMP_INTENT", finderJumpInfo.toByteArray());
        }
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).se(t40Var.getActivity(), intent, integer2, integer, integer3, integer4, integer5);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("PersonalCenterPurchasedContentEntry");
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.Mc((fk2.f3) mVarC, t40Var.getActivity(), 8L, 2L, false, 0, 0, null, 120, null);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((fk2.f3) mVarC2).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 2L, 11L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
