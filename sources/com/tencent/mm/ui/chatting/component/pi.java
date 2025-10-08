package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;

/* loaded from: classes7.dex */
public class pi implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f187961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wi f187962e;

    public pi(wi wiVar, Runnable runnable) {
        this.f187962e = wiVar;
        this.f187961d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f187961d.run();
        ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
        exitTrackRoomEvent.f51535g.f214558a = this.f187962e.f186947d.v();
        exitTrackRoomEvent.e();
    }
}
