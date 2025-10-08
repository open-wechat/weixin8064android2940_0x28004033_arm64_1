package com.tencent.mm.plugin.game.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class j4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f132997d;

    public j4(GameLibraryUI gameLibraryUI) {
        this.f132997d = gameLibraryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameLibraryUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        aw2.f.I(view, this.f132997d);
        GameLibraryUI gameLibraryUI = this.f132997d;
        com.tencent.mm.game.report.l.c(gameLibraryUI, 11, 1110, 999, 7, gameLibraryUI.B, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
