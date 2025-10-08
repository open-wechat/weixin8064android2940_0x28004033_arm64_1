package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class ib implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f189634d;

    public ib(RevokeMsgListener revokeMsgListener, Activity activity) {
        this.f189634d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f189634d.finish();
    }
}
