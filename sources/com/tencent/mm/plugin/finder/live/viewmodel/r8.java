package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveNormalOccupyUI3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import pp2.qa;
import wq4.al2;

/* loaded from: classes.dex */
public final class r8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ al2 f110916d;

    /* renamed from: e */
    public final /* synthetic */ s8 f110917e;

    public r8(al2 al2Var, s8 s8Var) {
        this.f110916d = al2Var;
        this.f110917e = s8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRolePrivacyEntranceUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.q1 q1Var = yc2.q1.N2;
        HashMap mapH = ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "3"), new oh5.l("type", "2"));
        al2 al2Var = this.f110916d;
        qa.j5(qaVar, q1Var, mapH, al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
        AppCompatActivity context = this.f110917e.getActivity();
        ((f12.a1) qaVar2).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.setClass(context, FinderLiveNormalOccupyUI3.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/FinderCommonLiveService", "goLivePrivacyUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/FinderCommonLiveService", "goLivePrivacyUI", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRolePrivacyEntranceUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
