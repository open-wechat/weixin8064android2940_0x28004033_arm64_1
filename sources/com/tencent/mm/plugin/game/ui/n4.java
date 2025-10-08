package com.tencent.mm.plugin.game.ui;

import android.app.Dialog;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class n4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.y1 f133221d;

    /* renamed from: e */
    public final /* synthetic */ o4 f133222e;

    public n4(o4 o4Var, com.tencent.mm.plugin.game.model.y1 y1Var) {
        this.f133222e = o4Var;
        this.f133221d = y1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o4 o4Var = this.f133222e;
        GameLibraryUI gameLibraryUI = o4Var.f133241e;
        GameLibraryUI.K6(gameLibraryUI, this.f133221d, gameLibraryUI.f132481t != 0);
        GameLibraryUI gameLibraryUI2 = o4Var.f133241e;
        gameLibraryUI2.f132480s = false;
        View view = gameLibraryUI2.f132483v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/ui/GameLibraryUI$9$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        GameLibraryUI gameLibraryUI3 = o4Var.f133241e;
        gameLibraryUI3.f132481t += 15;
        Dialog dialog = gameLibraryUI3.f132487z;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
