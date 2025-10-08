package com.tencent.mm.pluginsdk.ui.chat;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class t3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f180228d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180229e;

    public t3(ChatFooter chatFooter, String str) {
        this.f180229e = chatFooter;
        this.f180228d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f180229e.Q.j(this.f180228d);
    }
}
