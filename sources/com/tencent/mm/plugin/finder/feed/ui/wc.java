package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.al2;

/* loaded from: classes.dex */
public final class wc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f104854e;

    public wc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI, al2 al2Var) {
        this.f104853d = finderLiveVisitorRoleUI;
        this.f104854e = al2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
        AppCompatActivity context = this.f104853d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).df(context);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.N2;
        HashMap mapH = ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "4"), new oh5.l("type", "3"), new oh5.l("ref_scene", "5"));
        al2 al2Var = this.f104854e;
        pp2.qa.j5(qaVar, q1Var, mapH, al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVisitorRoleUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
