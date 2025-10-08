package com.tencent.mm.pluginsdk.ui.chat;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;

/* loaded from: classes7.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f180113d;

    public n(m mVar) {
        this.f180113d = mVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        this.f180113d.f180092a.f179645h.c();
        dialogInterface.dismiss();
    }
}
