package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ec implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeworkRoomUpgradeResultUI f61223d;

    public ec(WeworkRoomUpgradeResultUI weworkRoomUpgradeResultUI) {
        this.f61223d = weworkRoomUpgradeResultUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeworkRoomUpgradeResultUI", "click return wework", null);
        WeworkRoomUpgradeResultUI weworkRoomUpgradeResultUI = this.f61223d;
        WeworkRoomUpgradeResultUI.K6(weworkRoomUpgradeResultUI);
        weworkRoomUpgradeResultUI.finish();
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
