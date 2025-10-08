package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g20 f106590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f106591e;

    public f20(g20 g20Var, qd2.b0 b0Var) {
        this.f106590d = g20Var;
        this.f106591e = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v40 v40Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOtherBubble$refreshView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        md2.k4 k4Var = md2.k4.f304092a;
        g20 g20Var = this.f106590d;
        boolean z16 = k4Var.Z1(g20Var.f106697d) && !k4Var.A1();
        com.tencent.mm.sdk.platformtools.m2.j(g20Var.f106701h, "jump isAnchorLandscape:" + z16, null);
        qd2.b0 b0Var = this.f106591e;
        Integer numG = b0Var.g();
        if (numG != null) {
            int iIntValue = numG.intValue();
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = g20Var.f106698e;
            String jump_id = b0Var.f335569v.getJump_id();
            if (jump_id == null) {
                jump_id = "";
            }
            w62.c.c(cVar, eVar, 5, iIntValue, jump_id, 0, null, 0, 0, null, 0, 1008, null);
        }
        if (b0Var.f335626g) {
            if (md2.j4.f304079a.E()) {
                tw4.u7.makeText(g20Var.f106697d, "getJumpInfo!!", 0).show();
            }
            zd2.x0 x0Var = (zd2.x0) g20Var.f106698e.a(zd2.x0.class);
            long j16 = x0Var.f444313m;
            long j17 = x0Var.f444317q.getLong(0);
            int i16 = b0Var.f335570w;
            String strE = np2.c.e(g20Var.f106697d);
            tb2.e eVar2 = g20Var.f106698e;
            new i62.s(j16, j17, i16, strE, ((zd2.x0) eVar2.a(zd2.x0.class)).f444314n, b0Var.f335625f, new com.tencent.mm.protobuf.g(b0Var.f335569v.toByteArray()), k4Var.j1(eVar2, null), ((zd2.x0) eVar2.a(zd2.x0.class)).f444322v, null, 512, null).j().K(new e20(b0Var, z16, g20Var));
        } else if (z16) {
            qb2.nc ncVar = qb2.nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            if (k0Var != null && (v40Var = (v40) k0Var.getPlugin(v40.class)) != null) {
                Bundle bundle = new Bundle();
                bundle.putByteArray("POST_PORTRAIT_DATA", b0Var.f335569v.toByteArray());
                bundle.putInt("POST_PORTRAIT_DATA_TYPE", b0Var.f335570w);
                v40Var.n1("POST_PORTRAIT", bundle);
            }
        } else {
            g20.f106696m.a(g20Var.f106697d, b0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOtherBubble$refreshView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
