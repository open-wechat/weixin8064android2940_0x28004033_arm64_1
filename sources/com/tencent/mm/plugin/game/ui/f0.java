package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.u1 f132940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f132941e;

    public f0(g0 g0Var, com.tencent.mm.plugin.game.model.u1 u1Var) {
        this.f132941e = g0Var;
        this.f132940d = u1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0 g0Var = this.f132941e;
        GameCategoryUI gameCategoryUI = g0Var.f132951e;
        boolean z16 = gameCategoryUI.f132261m != 0;
        com.tencent.mm.plugin.game.model.u1 u1Var = this.f132940d;
        gameCategoryUI.f132262n = u1Var.f132047a.f386637e;
        LinkedList linkedList = u1Var.f132048b;
        if (z16) {
            d4 d4Var = gameCategoryUI.f132257f;
            d4Var.getClass();
            if (linkedList != null) {
                rg0.j1.e().j(new q4(d4Var, linkedList));
            }
        } else {
            d4 d4Var2 = gameCategoryUI.f132257f;
            d4Var2.getClass();
            if (linkedList != null) {
                ot4.d.b(new s4(d4Var2, linkedList), "game_get_download_info");
            }
        }
        GameCategoryUI gameCategoryUI2 = g0Var.f132951e;
        gameCategoryUI2.f132260i = false;
        View view = gameCategoryUI2.f132258g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameCategoryUI$5$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameCategoryUI$5$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        gameCategoryUI2.f132261m += 15;
        Dialog dialog = gameCategoryUI2.f132259h;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
