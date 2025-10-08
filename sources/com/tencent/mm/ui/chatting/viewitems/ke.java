package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.util.Pair;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ke implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pair f191644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191646f;

    public ke(ge geVar, Pair pair, String str, nx4.c cVar) {
        this.f191644d = pair;
        this.f191645e = str;
        this.f191646f = cVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 291) {
            de3.j jVar = (de3.j) bv4.n0.c(de3.j.class);
            ((ce3.l) jVar).ga(this.f191644d, 1, this.f191645e);
            Activity activityG = this.f191646f.g();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG);
            b4Var.f198353c = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.bre);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        }
    }
}
