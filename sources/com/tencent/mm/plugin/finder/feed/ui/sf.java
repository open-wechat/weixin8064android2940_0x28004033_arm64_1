package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

/* loaded from: classes.dex */
public final class sf implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderPlayListUI f104723a;

    public sf(FinderPlayListUI finderPlayListUI) {
        this.f104723a = finderPlayListUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", strYa);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[2] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        FinderPlayListUI finderPlayListUI = this.f104723a;
        lVarArr[3] = new oh5.l("ref_commentscene", Integer.valueOf(finderPlayListUI.getIntent().getIntExtra("key_from_comment_scene", 0)));
        AppCompatActivity context = finderPlayListUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        lVarArr[4] = new oh5.l("finder_username", np2.c.e(context));
        return ph5.c1.j(lVarArr);
    }
}
