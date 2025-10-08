package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ul implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104799a;

    public ul(FinderTopicTimelineUI finderTopicTimelineUI) {
        this.f104799a = finderTopicTimelineUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[7];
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
        FinderTopicTimelineUI finderTopicTimelineUI = this.f104799a;
        lVarArr[3] = new oh5.l("ref_commentscene", Integer.valueOf(finderTopicTimelineUI.getIntent().getIntExtra("key_from_comment_scene", 0)));
        AppCompatActivity context = finderTopicTimelineUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        lVarArr[4] = new oh5.l("finder_username", np2.c.e(context));
        lVarArr[5] = new oh5.l("slide_type", 0);
        lVarArr[6] = new oh5.l("collection_id", ah0.v.t(finderTopicTimelineUI.F));
        return ph5.c1.j(lVarArr);
    }
}
