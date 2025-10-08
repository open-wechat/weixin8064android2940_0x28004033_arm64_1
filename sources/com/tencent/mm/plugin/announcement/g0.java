package com.tencent.mm.plugin.announcement;

import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescStruct;
import nt0.b2;

/* loaded from: classes7.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70354d;

    public g0(RoomCardUI roomCardUI) {
        this.f70354d = roomCardUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        RoomCardUI roomCardUI = this.f70354d;
        RoomCardUI.K6(roomCardUI, 4);
        int intExtra = roomCardUI.getIntent().getIntExtra("from_scene", 0);
        ViewRoomDescStruct viewRoomDescStruct = new ViewRoomDescStruct();
        viewRoomDescStruct.f58706d = viewRoomDescStruct.b("ChatName", roomCardUI.f70321e, true);
        long j16 = 1;
        viewRoomDescStruct.f58709g = b2.G(roomCardUI.f70321e) ? 0L : 1L;
        viewRoomDescStruct.f58708f = roomCardUI.f70323g;
        viewRoomDescStruct.f58711i = viewRoomDescStruct.b("NoticeId", "" + roomCardUI.f70328o, true);
        if (!roomCardUI.f70324h) {
            j16 = roomCardUI.f70325i ? 2 : 0;
        }
        viewRoomDescStruct.f58707e = j16;
        viewRoomDescStruct.f58710h = intExtra;
        viewRoomDescStruct.k();
        roomCardUI.runOnUiThread(new f0(this));
    }
}
