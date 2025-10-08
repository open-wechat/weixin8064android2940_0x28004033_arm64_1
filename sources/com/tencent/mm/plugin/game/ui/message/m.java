package com.tencent.mm.plugin.game.ui.message;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMsgCenterUI f133136d;

    public m(GameMsgCenterUI gameMsgCenterUI) {
        this.f133136d = gameMsgCenterUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameMsgCenterUI gameMsgCenterUI = this.f133136d;
        gameMsgCenterUI.K6(0);
        com.tencent.mm.game.report.l.c(gameMsgCenterUI.getContext(), 13, 1303, 1, 2, gameMsgCenterUI.f133040e, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/GameMsgCenterUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
