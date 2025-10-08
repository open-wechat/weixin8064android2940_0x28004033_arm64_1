package com.tencent.mm.pluginsdk.ui.chat;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class s3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f180209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f180210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180211f;

    public s3(ChatFooter chatFooter, String str, long j16) {
        this.f180211f = chatFooter;
        this.f180209d = str;
        this.f180210e = j16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ChatFooter chatFooter = this.f180211f;
        chatFooter.Q.o(this.f180209d, (int) this.f180210e, chatFooter.getQuoteMsgInfo());
    }
}
