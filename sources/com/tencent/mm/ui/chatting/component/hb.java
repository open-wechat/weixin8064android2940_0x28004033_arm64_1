package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class hb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f187501d;

    public hb(pb pbVar) {
        this.f187501d = pbVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "dialog onCancel", null);
        pb pbVar = this.f187501d;
        Thread thread = pbVar.f187942x;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        pbVar.f187942x.interrupt();
    }
}
