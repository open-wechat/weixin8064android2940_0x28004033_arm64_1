package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class a6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f61090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoomAlphaProcessUI f61091e;

    public a6(RoomAlphaProcessUI roomAlphaProcessUI, boolean z16) {
        this.f61091e = roomAlphaProcessUI;
        this.f61090d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RoomAlphaProcessUI roomAlphaProcessUI = this.f61091e;
        Intent intent = new Intent(roomAlphaProcessUI, (Class<?>) RoomUpgradeUI.class);
        intent.setFlags(603979776);
        intent.putExtra("room_name", roomAlphaProcessUI.f60902e);
        intent.putExtra("upgrade_success", this.f61090d);
        RoomAlphaProcessUI roomAlphaProcessUI2 = this.f61091e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(roomAlphaProcessUI2, arrayList.toArray(), "com/tencent/mm/chatroom/ui/RoomAlphaProcessUI$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        roomAlphaProcessUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(roomAlphaProcessUI2, "com/tencent/mm/chatroom/ui/RoomAlphaProcessUI$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
