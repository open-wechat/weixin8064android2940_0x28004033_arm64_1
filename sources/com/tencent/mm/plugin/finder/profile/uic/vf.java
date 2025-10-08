package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import java.util.Map;

/* loaded from: classes2.dex */
public final class vf implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f117422a;

    /* renamed from: b */
    public final /* synthetic */ FinderProfileTabUIC f117423b;

    public vf(ViewGroup viewGroup, FinderProfileTabUIC finderProfileTabUIC) {
        this.f117422a = viewGroup;
        this.f117423b = finderProfileTabUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", strD);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        lVarArr[2] = new oh5.l("behaviour_session_id", strYa != null ? strYa : "");
        Context context = this.f117422a.getContext();
        FinderProfileUI finderProfileUI = context instanceof FinderProfileUI ? (FinderProfileUI) context : null;
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(finderProfileUI != null ? finderProfileUI.getA() : 32));
        lVarArr[4] = new oh5.l("finder_username", this.f117423b.t4());
        return ph5.c1.j(lVarArr);
    }
}
