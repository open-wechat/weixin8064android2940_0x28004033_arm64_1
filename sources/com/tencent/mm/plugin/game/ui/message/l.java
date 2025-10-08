package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameMsgCenterUI f133131d;

    public l(GameMsgCenterUI gameMsgCenterUI) {
        this.f133131d = gameMsgCenterUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f133131d.getContext(), 1, false);
        i1Var.f198461i = new e(this);
        i1Var.f198469q = new k(this);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
