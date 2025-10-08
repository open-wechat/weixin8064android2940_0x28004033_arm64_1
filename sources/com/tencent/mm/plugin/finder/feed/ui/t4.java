package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes.dex */
public final class t4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryUI f104744d;

    public t4(FinderGalleryUI finderGalleryUI) {
        this.f104744d = finderGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(it, "it");
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        FinderGalleryUI finderGalleryUI = this.f104744d;
        com.tencent.mm.plugin.finder.assist.j0.Oe((com.tencent.mm.plugin.finder.assist.j0) mVarC, finderGalleryUI, null, 2, null);
        AppCompatActivity context = finderGalleryUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        String str = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_context_id", string);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(2)) != null) {
            str = string2;
        }
        lVarArr[1] = new oh5.l("finder_tab_context_id", str);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        ((kq1.a) vVar).lc("teen_mode_umbrella", ph5.c1.j(lVarArr), 25496);
        return true;
    }
}
