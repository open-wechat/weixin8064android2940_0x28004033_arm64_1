package com.tencent.mm.plugin.finder.profile.uic;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class p implements tw4.r4 {

    /* renamed from: a */
    public final /* synthetic */ i0 f117212a;

    public p(i0 i0Var) {
        this.f117212a = i0Var;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        if (menuItem.getItemId() == 10002) {
            kotlin.jvm.internal.o.d(view);
            oh5.l[] lVarArr = new oh5.l[5];
            i0 i0Var = this.f117212a;
            lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(i0Var.O3()));
            lVarArr[1] = new oh5.l("source_feed_sessionbuffer", (String) ((oh5.n) i0Var.C).getValue());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            lVarArr[2] = new oh5.l("finder_tab_context_id", fx1.b.d());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            lVarArr[3] = new oh5.l("finder_context_id", fx1.b.c());
            AppCompatActivity context = i0Var.getActivity();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            lVarArr[4] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
            j42.o0.e(view, "recommend_to_friends", 8, 0, false, true, ph5.c1.j(lVarArr), null, 76, null);
        }
    }
}
