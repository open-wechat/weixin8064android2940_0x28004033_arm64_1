package com.tencent.mm.plugin.game.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class h implements View.OnLongClickListener {
    public h(GameImagePreviewUI gameImagePreviewUI) {
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/GameImagePreviewUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ie0.a.i(true, this, "com/tencent/mm/plugin/game/chatroom/ui/GameImagePreviewUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
