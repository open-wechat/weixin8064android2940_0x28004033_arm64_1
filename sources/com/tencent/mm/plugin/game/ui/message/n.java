package com.tencent.mm.plugin.game.ui.message;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMsgCenterUI f133143d;

    public n(GameMsgCenterUI gameMsgCenterUI) {
        this.f133143d = gameMsgCenterUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameMsgCenterUI gameMsgCenterUI = this.f133143d;
        gameMsgCenterUI.K6(1);
        com.tencent.mm.game.report.l.c(gameMsgCenterUI.getContext(), 13, 1303, 2, 2, gameMsgCenterUI.f133040e, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
