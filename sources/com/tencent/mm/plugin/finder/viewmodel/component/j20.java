package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class j20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f126728e;

    public j20(t40 t40Var, FinderJumpInfo finderJumpInfo) {
        this.f126727d = t40Var;
        this.f126728e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initLiveRewardGainCell$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("FinderLiveIncomeEntrance");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("FinderLiveIncomeEntrance");
        oh5.f0 f0Var = null;
        t40 t40Var = this.f126727d;
        if (kr2VarG0 != null && raVarI0 != null) {
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 2, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
        }
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("FinderLiveIncomeEntrance");
        FinderJumpInfo finderJumpInfo = this.f126728e;
        if (finderJumpInfo != null) {
            y42.t2.g(y42.t2.f429717a, t40Var.getContext(), new y42.l0(finderJumpInfo), 0, null, 12, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).h(t40Var.getActivity(), null, "", 1, false, "");
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).qc(t40Var.getActivity(), t40Var.F, false, 2L, 9L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initLiveRewardGainCell$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
