package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ d5 f109215d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f109216e;

    public z4(d5 d5Var, ViewGroup viewGroup) {
        this.f109215d = d5Var;
        this.f109216e = viewGroup;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        d5 d5Var = this.f109215d;
        if (itemId == 0) {
            if (!d5Var.f106337s) {
                d5Var.s1();
                return;
            }
            ViewGroup viewGroup = d5Var.f3734d;
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(viewGroup.getContext());
            r1Var.g(viewGroup.getContext().getString(R.string.ceb));
            r1Var.a(true);
            r1Var.m(R.string.gdu);
            r1Var.k(Color.parseColor("#FF6146"));
            r1Var.j(viewGroup.getContext().getString(R.string.ecb));
            r1Var.b(new a5(d5Var));
            r1Var.o();
            return;
        }
        if (itemId == 2) {
            if (!((zd2.v0) d5Var.P0(zd2.v0.class)).O4) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_MANUAL", true);
                bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_IF_CLOSE_LIVE", false);
                d5Var.f106334p.statusChange(aj0.b.H, bundle);
                return;
            }
            qw2.s1 s1Var = (qw2.s1) bv4.n0.c(qw2.s1.class);
            ViewGroup viewGroup2 = this.f109216e;
            Context context = viewGroup2.getContext();
            String string = ((zd2.v0) d5Var.P0(zd2.v0.class)).Q4;
            if (string == null && (string = ((zd2.x0) d5Var.P0(zd2.x0.class)).f444317q.getString(22)) == null) {
                string = "";
            }
            int i17 = ((zd2.v0) d5Var.P0(zd2.v0.class)).R4;
            Boolean bool = Boolean.FALSE;
            ((qw2.g1) s1Var).ga(context, string, i17, bool, bool, Long.valueOf(((zd2.x0) d5Var.P0(zd2.x0.class)).f444317q.getLong(0)));
            Context context2 = viewGroup2.getContext();
            AppCompatActivity appCompatActivity = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
            if (appCompatActivity != null) {
                appCompatActivity.finish();
            }
        }
    }
}
