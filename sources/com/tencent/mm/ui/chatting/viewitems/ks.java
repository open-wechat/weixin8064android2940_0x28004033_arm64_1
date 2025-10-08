package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;

/* loaded from: classes7.dex */
public class ks implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gt f191688d;

    /* renamed from: e */
    public final /* synthetic */ ms f191689e;

    public ks(ms msVar, gt gtVar) {
        this.f191689e = msVar;
        this.f191688d = gtVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
        exitTrackRoomEvent.f51535g.f214558a = ((x03.v0) xv0.d.b()).f419290u;
        exitTrackRoomEvent.e();
        this.f191689e.b(this.f191688d);
        dialogInterface.dismiss();
    }
}
