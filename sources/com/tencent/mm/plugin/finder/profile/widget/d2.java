package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.oj;
import wq4.ln0;

/* loaded from: classes2.dex */
public final class d2 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117674a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f117675b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f117676c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.k0 f117677d;

    public d2(View header, AppCompatActivity activity, boolean z16) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117674a = activity;
        this.f117675b = z16;
        this.f117676c = oh5.h.a(new c2(header));
        this.f117677d = new b2(this);
    }

    public final y32.k0 a() {
        return (y32.k0) ((oh5.n) this.f117676c).getValue();
    }

    public final void b(String authorFinderUsername) {
        FrameLayout finderProfileMemberBtn;
        TextView finderProfileMemberBtnTv;
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        rj.l lVar = com.tencent.mm.plugin.finder.profile.uic.n2.f117144s;
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) com.tencent.mm.plugin.finder.profile.uic.n2.f117144s.get(authorFinderUsername);
        ln0 ln0Var = j2Var != null ? j2Var.f116978u : null;
        if (a().f429201f0.getVisibility() != 0) {
            a().N.f429250b.setVisibility(8);
            finderProfileMemberBtn = a().O.f429250b;
            kotlin.jvm.internal.o.f(finderProfileMemberBtn, "finderProfileMemberBtn");
            finderProfileMemberBtnTv = a().O.f429252d;
            kotlin.jvm.internal.o.f(finderProfileMemberBtnTv, "finderProfileMemberBtnTv");
        } else {
            a().O.f429250b.setVisibility(8);
            finderProfileMemberBtn = a().N.f429250b;
            kotlin.jvm.internal.o.f(finderProfileMemberBtn, "finderProfileMemberBtn");
            finderProfileMemberBtnTv = a().N.f429252d;
            kotlin.jvm.internal.o.f(finderProfileMemberBtnTv, "finderProfileMemberBtnTv");
            a().N.f429251c.setVisibility(8);
        }
        if (ln0Var == null) {
            finderProfileMemberBtn.setVisibility(8);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeaderMemberWidget", "memberStatus %d visitorStatus %d", Integer.valueOf(ln0Var.f404251d), Integer.valueOf(ln0Var.f404252e));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(finderProfileMemberBtn, "member_zone");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(finderProfileMemberBtn, 40, 25496);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("finder_username", authorFinderUsername);
        fz fzVar = jz.f126821y1;
        AppCompatActivity appCompatActivity = this.f117674a;
        jz jzVarF = fzVar.f(appCompatActivity);
        lVarArr[1] = new oh5.l("finder_tab_context_id", jzVarF != null ? jzVarF.f126836q : null);
        jz jzVarF2 = fzVar.f(appCompatActivity);
        lVarArr[2] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(appCompatActivity);
        lVarArr[3] = new oh5.l("behaviour_session_id", jzVarF3 != null ? jzVarF3.f126833p : null);
        jz jzVarF4 = fzVar.f(appCompatActivity);
        lVarArr[4] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        ((kq1.a) vVar).Xd(finderProfileMemberBtn, ph5.c1.j(lVarArr));
        int i16 = ln0Var.f404251d;
        if (i16 != 1 && i16 != 2) {
            finderProfileMemberBtn.setVisibility(8);
            return;
        }
        finderProfileMemberBtn.setVisibility(0);
        if (ln0Var.f404252e == 2 || kotlin.jvm.internal.o.b(authorFinderUsername, np2.c.e(appCompatActivity))) {
            k9 k9Var = k9.f99846a;
            ah0.v.x(k9.f99866k, appCompatActivity, this.f117677d);
        }
        oj.o0(finderProfileMemberBtnTv.getPaint(), 0.8f);
        finderProfileMemberBtn.setOnClickListener(new a2(this, ln0Var, authorFinderUsername));
    }
}
