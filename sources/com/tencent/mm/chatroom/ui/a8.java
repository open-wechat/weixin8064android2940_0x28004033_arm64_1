package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoomUpgradeUI f61093d;

    public a8(RoomUpgradeUI roomUpgradeUI) {
        this.f61093d = roomUpgradeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomUpgradeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RoomUpgradeUI roomUpgradeUI = this.f61093d;
        int i16 = roomUpgradeUI.f60967v;
        if (i16 != 1) {
            if (i16 == 2 || i16 == 5) {
                if (roomUpgradeUI.f60969x) {
                    roomUpgradeUI.K6();
                } else {
                    Intent intent = new Intent(roomUpgradeUI, (Class<?>) RoomAnnouncementUI.class);
                    intent.putExtra("need_bind_mobile", false);
                    intent.putExtra("RoomInfo_Id", roomUpgradeUI.f60953e);
                    roomUpgradeUI.startActivityForResult(intent, 600);
                }
            }
        } else if (roomUpgradeUI.f60969x) {
            u7.a(roomUpgradeUI, roomUpgradeUI.f60953e, true);
        } else {
            Intent intent2 = new Intent(roomUpgradeUI, (Class<?>) RoomAnnouncementUI.class);
            intent2.putExtra("need_bind_mobile", true);
            intent2.putExtra("RoomInfo_Id", roomUpgradeUI.f60953e);
            roomUpgradeUI.startActivityForResult(intent2, 600);
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/RoomUpgradeUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
