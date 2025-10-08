package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.al2;

/* loaded from: classes.dex */
public final class af implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderNewManagementUI f103937d;

    /* renamed from: e */
    public final /* synthetic */ al2 f103938e;

    public af(FinderNewManagementUI finderNewManagementUI, al2 al2Var) {
        this.f103937d = finderNewManagementUI;
        this.f103938e = al2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderNewManagementUI finderNewManagementUI = this.f103937d;
        if (finderNewManagementUI.getContext() instanceof MMActivity) {
            Intent intent2 = !(finderNewManagementUI.getContext() instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.putExtra("KEY_CAN_MODEI_ALIAS", true);
            intent.putExtra("KEY_SOURCE", 2);
            intent.putExtra("KEY_IS_FROM_SETTING", true);
            intent.setClass(finderNewManagementUI.getContext(), FinderSelectIdentityUI.class);
            finderNewManagementUI.getContext().startActivityForResult(intent, 1010);
        }
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.N2;
        HashMap mapH = ph5.c1.h(new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "3"), new oh5.l("type", "1"));
        al2 al2Var = this.f103938e;
        pp2.qa.j5(qaVar, q1Var, mapH, al2Var != null ? al2Var.getString(1) : null, al2Var != null ? Integer.valueOf(al2Var.getInteger(5)).toString() : null, null, null, false, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderNewManagementUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
