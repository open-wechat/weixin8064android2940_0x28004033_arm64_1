package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class z5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f61648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f61649e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RoomAlphaProcessUI f61650f;

    public z5(RoomAlphaProcessUI roomAlphaProcessUI, boolean z16, int i16) {
        this.f61650f = roomAlphaProcessUI;
        this.f61648d = z16;
        this.f61649e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        RoomAlphaProcessUI roomAlphaProcessUI = this.f61650f;
        Intent intent = new Intent(roomAlphaProcessUI, (Class<?>) RoomUpgradeUI.class);
        intent.setFlags(603979776);
        intent.putExtra("room_name", roomAlphaProcessUI.f60902e);
        intent.putExtra("upgrade_success", this.f61648d);
        intent.putExtra("left_quota", this.f61649e);
        RoomAlphaProcessUI roomAlphaProcessUI2 = this.f61650f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(roomAlphaProcessUI2, arrayList.toArray(), "com/tencent/mm/chatroom/ui/RoomAlphaProcessUI$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        roomAlphaProcessUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(roomAlphaProcessUI2, "com/tencent/mm/chatroom/ui/RoomAlphaProcessUI$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
