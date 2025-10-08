package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.format.Time;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import dz0.na;
import nt0.kc;
import wq4.k91;

/* loaded from: classes.dex */
public final class m9 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f110803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k91 f110804e;

    public m9(o9 o9Var, k91 k91Var) {
        this.f110803d = o9Var;
        this.f110804e = k91Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        int itemId = menuItem.getItemId();
        o9 o9Var = this.f110803d;
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            o55.r rVar = o9Var.f110851i;
            if (rVar != null) {
                rVar.a();
            }
            o9Var.getClass();
            o9Var.f110852m = new com.tencent.mm.ui.widget.dialog.i1((Context) o9Var.getContext(), 1, false);
            View viewInflate = View.inflate(o9Var.getContext(), R.layout.bqn, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.i77);
            textView.setText(o9Var.getContext().getResources().getString(R.string.ehp));
            textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
            com.tencent.mm.ui.widget.dialog.i1 i1Var = o9Var.f110852m;
            if (i1Var != null) {
                i1Var.r(viewInflate, false);
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = o9Var.f110852m;
            if (i1Var2 != null) {
                i1Var2.f198461i = new g9(o9Var);
            }
            if (i1Var2 != null) {
                i1Var2.f198469q = new k9(o9Var);
            }
            if (i1Var2 != null) {
                i1Var2.u();
                return;
            }
            return;
        }
        o55.r rVar2 = o9Var.f110851i;
        if (rVar2 != null) {
            rVar2.a();
        }
        int iE = kc.e();
        com.tencent.mm.sdk.platformtools.m2.j(o9Var.f110846d, "showPopupMenu modifyTime:" + o9Var.f110859t + ",serverTime:" + iE, null);
        String string = o9Var.getContext().getResources().getString(R.string.ehr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        long j16 = o9Var.f110859t;
        if (j16 == Long.MIN_VALUE) {
            tw4.u7.makeText(o9Var.getContext(), string, 0).show();
            return;
        }
        if (j16 - kc.e() <= 0) {
            na naVar = (na) bv4.n0.c(na.class);
            AppCompatActivity activity = o9Var.getActivity();
            Intent intent = new Intent();
            k91 k91Var = this.f110804e;
            intent.putExtra("KEY_ALIAS_VISITOR_NICKNAME", k91Var.getString(0));
            intent.putExtra("KEY_ALIAS_VISITOR_AVATAR", k91Var.getString(1));
            intent.putExtra("KEY_SOURCE", o9Var.getIntent().getIntExtra("KEY_SOURCE", 0));
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).yc(activity, intent, 1);
            return;
        }
        o9Var.getClass();
        Time time = new Time();
        time.set(o9Var.f110859t * 1000);
        String string2 = o9Var.getContext().getResources().getString(R.string.ehq, qp4.s.a(o9Var.getContext().getString(R.string.fcl), time));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(o9Var.getContext());
        if (string.length() == 0) {
            r1Var.g(string2);
        } else {
            r1Var.t(string);
            r1Var.g(string2);
        }
        String string3 = o9Var.getContext().getResources().getString(R.string.d3z);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        r1Var.n(string3);
        r1Var.l(new f9(o9Var));
        r1Var.o();
    }
}
