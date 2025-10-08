package com.tencent.mm.plugin.game.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class u4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y4 f133335d;

    public u4(y4 y4Var) {
        this.f133335d = y4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameListAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof com.tencent.mm.plugin.game.model.b)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameListAdapter", "No button tag retrived, ignore click", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameListAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.game.model.b bVar = (com.tencent.mm.plugin.game.model.b) view.getTag();
        y4 y4Var = this.f133335d;
        if (!y4Var.f133428q.containsKey(bVar.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameListAdapter", "No DownloadInfo found", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameListAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.game.model.c0 c0Var = (com.tencent.mm.plugin.game.model.c0) y4Var.f133428q.get(bVar.field_appId);
        c0Var.a(y4Var.f133425n);
        s sVar = y4Var.f133430s;
        sVar.f133293h = bVar.f131788q2;
        sVar.f133292g = y4Var.f133427p;
        sVar.a(bVar, c0Var);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameListAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
