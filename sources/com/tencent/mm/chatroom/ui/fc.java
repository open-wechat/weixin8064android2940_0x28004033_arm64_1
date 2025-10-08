package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class fc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeworkRoomUpgradeResultUI f61245d;

    public fc(WeworkRoomUpgradeResultUI weworkRoomUpgradeResultUI) {
        this.f61245d = weworkRoomUpgradeResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeworkRoomUpgradeResultUI weworkRoomUpgradeResultUI = this.f61245d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeworkRoomUpgradeResultUI", "[goToChattingUI] username:%s", weworkRoomUpgradeResultUI.f61068e);
        Intent intentPutExtra = new Intent().putExtra("Main_User", weworkRoomUpgradeResultUI.f61068e);
        intentPutExtra.putExtra("From_fail_notify", true);
        intentPutExtra.addFlags(67108864);
        intentPutExtra.addFlags(536870912);
        oq4.l.u(weworkRoomUpgradeResultUI, "com.tencent.mm.ui.LauncherUI", intentPutExtra, null);
        weworkRoomUpgradeResultUI.finish();
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
