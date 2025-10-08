package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class h4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f191348d;

    /* renamed from: e */
    public final /* synthetic */ String f191349e;

    /* renamed from: f */
    public final /* synthetic */ String f191350f;

    /* renamed from: g */
    public final /* synthetic */ String f191351g;

    /* renamed from: h */
    public final /* synthetic */ String f191352h;

    /* renamed from: i */
    public final /* synthetic */ String f191353i;

    /* renamed from: m */
    public final /* synthetic */ String f191354m;

    /* renamed from: n */
    public final /* synthetic */ String f191355n;

    /* renamed from: o */
    public final /* synthetic */ nx4.c f191356o;

    public h4(j4 j4Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, nx4.c cVar) {
        this.f191348d = str;
        this.f191349e = str2;
        this.f191350f = str3;
        this.f191351g = str4;
        this.f191352h = str5;
        this.f191353i = str6;
        this.f191354m = str7;
        this.f191355n = str8;
        this.f191356o = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_scene", 1);
        intent.putExtra("key_receiver", this.f191348d);
        intent.putExtra("key_receivertitle", this.f191349e);
        intent.putExtra("key_sendertitle", this.f191350f);
        intent.putExtra("key_sender_des", this.f191351g);
        intent.putExtra("key_receiver_des", this.f191352h);
        intent.putExtra("key_url", this.f191353i);
        intent.putExtra("key_templateid", this.f191354m);
        intent.putExtra("key_sceneid", this.f191355n);
        oq4.l.j(this.f191356o.g(), "wallet_index", ".ui.WalletSendC2CMsgUI", intent, null);
    }
}
