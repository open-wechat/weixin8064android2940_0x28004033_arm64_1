package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class j4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f61313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModRemarkRoomNameUI f61314e;

    public j4(ModRemarkRoomNameUI modRemarkRoomNameUI, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f61314e = modRemarkRoomNameUI;
        this.f61313d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.roomsdk.model.factory.a aVar = this.f61313d;
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61314e;
        aVar.c(modRemarkRoomNameUI.getContext(), modRemarkRoomNameUI.getString(R.string.f46545yv), modRemarkRoomNameUI.getString(R.string.bcr), false, false, null);
    }
}
