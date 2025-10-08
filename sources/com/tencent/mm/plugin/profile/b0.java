package com.tencent.mm.plugin.profile;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExitTrackRoomEvent;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f144582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f144583e;

    public b0(l lVar, d3 d3Var) {
        this.f144583e = lVar;
        this.f144582d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213550b = true;
        talkRoomServerEvent.e();
        ExitTrackRoomEvent exitTrackRoomEvent = new ExitTrackRoomEvent();
        exitTrackRoomEvent.f51535g.f214558a = ((x03.v0) xv0.d.b()).f419290u;
        exitTrackRoomEvent.e();
        l lVar = this.f144583e;
        lVar.u(this.f144582d, lVar.f144801d);
        dialogInterface.dismiss();
    }
}
