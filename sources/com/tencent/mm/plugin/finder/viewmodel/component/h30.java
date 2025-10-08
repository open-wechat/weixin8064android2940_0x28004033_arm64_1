package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderFavFeedUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class h30 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126517d;

    public h30(t40 t40Var) {
        this.f126517d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f126517d;
        t40Var.I3();
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("Personal_Center_FavList_Entrance");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("Personal_Center_FavList_Entrance");
        if (kr2VarG0 != null && raVarI0 != null) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            AppCompatActivity context = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            fk2.f3.ob(f3Var, "4", 6, 2, 0, 0, 0, null, null, 0L, jzVar != null ? jzVar.J3() : null, 0, 0, 3520, null);
            fk2.q2 q2Var = fk2.q2.f230565a;
            AppCompatActivity context2 = t40Var.getActivity();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
            fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 2, jzVar2 != null ? jzVar2.J3() : null, 0, null, 0, 0, 480, null);
        }
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("Personal_Center_FavList_Entrance");
        Intent intent = new Intent();
        fz.e(jz.f126821y1, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity activity = t40Var.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        j0Var.getClass();
        intent.setClass(mMActivity, FinderFavFeedUI.class);
        mMActivity.startActivityForResult(intent, 1);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((fk2.f3) mVarC2).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 2L, 3L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : t40Var.f127840e != null ? r1.getInteger(9) : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        t40Var.d4(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
