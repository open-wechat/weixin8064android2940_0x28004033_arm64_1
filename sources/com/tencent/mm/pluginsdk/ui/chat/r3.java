package com.tencent.mm.pluginsdk.ui.chat;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f180199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180200e;

    public r3(ChatFooter chatFooter, String str) {
        this.f180200e = chatFooter;
        this.f180199d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f180200e.Q.j(this.f180199d);
    }
}
