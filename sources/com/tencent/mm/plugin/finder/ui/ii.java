package com.tencent.mm.plugin.finder.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.Map;

/* loaded from: classes.dex */
public final class ii implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121703a;

    public ii(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f121703a = finderShareFeedRelUI;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[3];
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", strC);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[1] = new oh5.l("finder_tab_context_id", strD != null ? strD : "");
        AppCompatActivity context = this.f121703a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(((jz) d05.z.f207384a.a(context).a(jz.class)).f126830m));
        return ph5.c1.j(lVarArr);
    }
}
