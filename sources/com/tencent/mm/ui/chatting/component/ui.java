package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;

/* loaded from: classes7.dex */
public class ui implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wi f188222d;

    public ui(wi wiVar) {
        this.f188222d = wiVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        wi wiVar = this.f188222d;
        wiVar.l0(wiVar.f186947d.v());
    }
}
