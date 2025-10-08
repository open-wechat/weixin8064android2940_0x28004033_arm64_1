package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;
import wq4.ss0;

/* loaded from: classes.dex */
public final class yz implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c00 f128434a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf2.j0 f128435b;

    public yz(c00 c00Var, sf2.j0 j0Var) {
        this.f128434a = c00Var;
        this.f128435b = j0Var;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        String str;
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            str = "collection_card_nointerest";
        } else if (itemId != 2) {
            return;
        } else {
            str = "close_continue_watch";
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, str);
        aVar.ae(view, com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX, 25496);
        AppCompatActivity context = this.f128434a.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        ss0 ss0Var = (ss0) this.f128435b.f355421d.getCustom(0);
        lVarArr[2] = new oh5.l("collection_id", ah0.v.t(ss0Var != null ? ss0Var.getLong(0) : 0L));
        aVar.Xd(view, ph5.c1.j(lVarArr));
    }
}
