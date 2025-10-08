package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class n10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f127147e;

    public n10(t40 t40Var, FinderJumpInfo finderJumpInfo) {
        this.f127146d = t40Var;
        this.f127147e = finderJumpInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$accountAbnormal$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        t40 t40Var = this.f127146d;
        z8VarKe.D("PersonalCenterBanEntry", t40Var.f127839d);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        FinderJumpInfo finderJumpInfo = this.f127147e;
        if (finderJumpInfo != null) {
            y42.t2.g(y42.t2.f429717a, t40Var.getContext(), new y42.l0(finderJumpInfo), 0, null, 12, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            q12.b bVarT = k12.a.T(k12.b.f285577e, t40Var.f127839d, false, 2, null);
            if (bVarT == null || (string = bVarT.D0().getString(32)) == null) {
                f0Var2 = null;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", "[handleJumpError] jumpJson=".concat(string), null);
                q52.o oVar = new q52.o();
                Context context = view.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                oVar.d((MMActivity) context, 0, string, 0);
            }
            if (f0Var2 == null) {
                t40Var.getIntent().putExtra("finder_username", t40Var.f127839d);
                t40Var.getIntent().putExtra("KEY_FINDER_SELF_FLAG", true);
                fz.e(jz.f126821y1, t40Var.getActivity(), t40Var.getIntent(), 0L, null, 0, 0, false, 0, 252, null);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(t40Var.getActivity(), t40Var.getIntent());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$accountAbnormal$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
