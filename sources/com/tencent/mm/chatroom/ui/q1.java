package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s80.f f61467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DelChatroomMemberUI f61468e;

    public q1(DelChatroomMemberUI delChatroomMemberUI, s80.f fVar) {
        this.f61468e = delChatroomMemberUI;
        this.f61467d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        s80.f fVar = this.f61467d;
        if (fVar != null) {
            ((com.tencent.mm.roomsdk.model.factory.h) fVar).a();
        }
        com.tencent.mm.roomsdk.model.factory.a aVar = this.f61468e.f60811r;
        if (aVar != null) {
            aVar.a();
        }
    }
}
