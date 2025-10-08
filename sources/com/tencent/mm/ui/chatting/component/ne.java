package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ne implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f187843d;

    public ne(oe oeVar, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f187843d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f187843d.a();
    }
}
