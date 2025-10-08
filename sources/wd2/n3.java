package wd2;

import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import qb2.nc;
import wq4.hl4;
import wq4.s62;

/* loaded from: classes.dex */
public final class n3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f390976d;

    public n3(x3 x3Var) {
        this.f390976d = x3Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        x3 x3Var = this.f390976d;
        ((TextView) ((oh5.n) x3Var.W).getValue()).setText(menuItem.getTitle());
        int itemId = menuItem.getItemId();
        boolean z16 = false;
        oh5.g gVar = x3Var.N;
        if (itemId == 0) {
            x3Var.h4(false);
            x3Var.f391176v1 = new s62();
            x3Var.V1 = 0;
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        } else if (itemId == x3Var.T1) {
            md2.j4 j4Var = md2.j4.f304079a;
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && v0Var.P4) {
                z16 = true;
            }
            if (j4Var.F(z16)) {
                x3Var.d4();
            }
        } else if (itemId == x3Var.U1) {
            x3Var.V1 = 0;
            if (x3Var.D3()) {
                ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
                ((RelativeLayout) ((oh5.n) x3Var.Q).getValue()).setOnClickListener(new p3(x3Var));
                ((RelativeLayout) ((oh5.n) x3Var.S).getValue()).setOnClickListener(new q3(x3Var));
                x3Var.h4(true);
                x3Var.i4(hl4.Auto);
            }
        }
        x3Var.f391157j2 = true;
        x3Var.C3();
    }
}
