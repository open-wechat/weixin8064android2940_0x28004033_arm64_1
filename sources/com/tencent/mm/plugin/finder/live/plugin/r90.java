package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r90 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ qd2.g0 f108073d;

    /* renamed from: e */
    public final /* synthetic */ w90 f108074e;

    /* renamed from: f */
    public final /* synthetic */ gf5.m20 f108075f;

    public r90(qd2.g0 g0Var, w90 w90Var, gf5.m20 m20Var) {
        this.f108073d = g0Var;
        this.f108074e = w90Var;
        this.f108075f = m20Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f108073d.f335584v.getBoolean(2);
        w62.c cVar = w62.c.f389175a;
        w90 w90Var = this.f108074e;
        tb2.e eVar = w90Var.f108830e;
        int i16 = z16 ? 4 : 3;
        gf5.m20 m20Var = this.f108075f;
        String strB = m20Var != null ? m20Var.b() : null;
        if (strB == null) {
            strB = "";
        }
        w62.c.c(cVar, eVar, i16, 12, strB, 0, null, 0, 4, null, 0, j61.w0.CTRL_INDEX, null);
        String strB2 = m20Var != null ? m20Var.b() : null;
        if (strB2 == null) {
            strB2 = "";
        }
        String str = w90Var.f108833h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "click btn, categoryId = " + strB2 + ", isLiked=" + z16, null);
        Context context = w90Var.f108829d;
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI != null) {
            gf5.qz qzVar = new gf5.qz();
            gf5.vc0 vc0Var = gf5.vc0.TingScene_UnDefined;
            qzVar.f243832q = 2201;
            boolean[] zArr = qzVar.f243837v;
            zArr[12] = true;
            qzVar.f243824f = z16;
            zArr[3] = true;
            qzVar.f243823e = strB2;
            zArr[4] = true;
            qzVar.f243826h = 0;
            zArr[6] = true;
            qzVar.f243831p = 6;
            zArr[11] = true;
            qzVar.f243825g = false;
            zArr[5] = true;
            ((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).ma(new vj.ca(mMFinderUI, qzVar, false, null, null, 28, null), w90Var.f108841s);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "click btn, not activity", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTingBubble$refreshView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
