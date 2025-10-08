package com.tencent.mm.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.ui.contact.VoipAddressUI;

/* loaded from: classes7.dex */
public class xf implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ hg f199194d;

    public xf(hg hgVar) {
        this.f199194d = hgVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
        exitTrackRoomEvent.f51535g.f214558a = ((x03.v0) xv0.d.b()).f419290u;
        exitTrackRoomEvent.e();
        VoipAddressUI.p7(this.f199194d.f195716t);
        dialogInterface.dismiss();
    }
}
