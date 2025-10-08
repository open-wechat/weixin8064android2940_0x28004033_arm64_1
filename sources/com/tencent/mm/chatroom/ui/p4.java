package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f61452d;

    /* renamed from: e */
    public final /* synthetic */ ModRemarkRoomNameUI f61453e;

    public p4(ModRemarkRoomNameUI modRemarkRoomNameUI, int i16) {
        this.f61453e = modRemarkRoomNameUI;
        this.f61452d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61453e;
        Integer numValueOf = Integer.valueOf(modRemarkRoomNameUI.f60893o.getHeight());
        int i16 = this.f61452d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemarkRoomNameUI", "inputContainer.height: %d, screenHeight: %d", numValueOf, Integer.valueOf(i16));
        if (modRemarkRoomNameUI.f60893o.getHeight() > i16) {
            modRemarkRoomNameUI.f60892n.scrollBy(0, modRemarkRoomNameUI.f60893o.getHeight() - i16);
        }
    }
}
