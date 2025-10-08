package com.tencent.mm.plugin.game.ui.message;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import tw4.t4;
import tw4.u7;
import vt2.s1;

/* loaded from: classes9.dex */
public class g1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f133107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f133108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f133109f;

    public g1(j1 j1Var, h1 h1Var, View view) {
        this.f133109f = j1Var;
        this.f133107d = h1Var;
        this.f133108e = view;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 11) {
            ((p1) ((s1) bv4.n0.c(s1.class))).ga().delete(this.f133107d.f133114a, new String[0]);
            i1 i1Var = this.f133109f.f133128e;
            if (i1Var != null) {
                i1Var.a();
                return;
            }
            return;
        }
        if (menuItem.getItemId() != 12) {
            if (menuItem.getItemId() == 13) {
                aw2.f.C(this.f133107d.f133114a.D2.f132125s, false);
                u7.h(this.f133108e.getContext(), a3.f181964e.getString(R.string.fpc));
                return;
            }
            return;
        }
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(a3.f181964e.getString(R.string.fon));
        r1Var.m(R.string.foo);
        r1Var.a(true);
        r1Var.b(new f1(this));
        r1Var.e(new e1(this));
        r1Var.o();
    }
}
