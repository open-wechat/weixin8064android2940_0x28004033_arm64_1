package com.tencent.mm.ui.chatting.view;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class i implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f190361d;

    public i(j jVar) {
        this.f190361d = jVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        j jVar = this.f190361d;
        jVar.getClass();
        jVar.f190363d.onDismiss();
    }
}
