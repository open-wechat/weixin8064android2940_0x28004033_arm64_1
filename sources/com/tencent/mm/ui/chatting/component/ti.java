package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ti implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f188158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wi f188159e;

    public ti(wi wiVar, boolean z16) {
        this.f188159e = wiVar;
        this.f188158d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f188159e.p0(this.f188158d ? "fromBanner" : "fromPluginTalk");
    }
}
