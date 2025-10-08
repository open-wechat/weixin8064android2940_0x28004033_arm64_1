package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import java.util.Map;

/* loaded from: classes2.dex */
public final class eh implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTimeLineUI f104220a;

    public eh(FinderProfileTimeLineUI finderProfileTimeLineUI) {
        this.f104220a = finderProfileTimeLineUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        FinderProfileTimeLineUI finderProfileTimeLineUI = this.f104220a;
        Intent intent = finderProfileTimeLineUI.getIntent();
        String strValueOf = String.valueOf(intent != null ? intent.getStringExtra("key_extra_info") : null);
        if (ym5.l.e(strValueOf)) {
            strValueOf = rz.m.f350841a;
        }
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
        lVarArr[3] = new oh5.l("extra_info", strValueOf);
        Intent intent2 = finderProfileTimeLineUI.getIntent();
        lVarArr[4] = new oh5.l("enter_source_info", String.valueOf(intent2 != null ? intent2.getStringExtra("key_enter_source_info") : null));
        return ph5.c1.j(lVarArr);
    }
}
