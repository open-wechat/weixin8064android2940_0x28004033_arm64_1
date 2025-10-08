package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class r4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f192224d;

    /* renamed from: e */
    public final /* synthetic */ String f192225e;

    /* renamed from: f */
    public final /* synthetic */ String f192226f;

    /* renamed from: g */
    public final /* synthetic */ String f192227g;

    /* renamed from: h */
    public final /* synthetic */ String f192228h;

    /* renamed from: i */
    public final /* synthetic */ String f192229i;

    /* renamed from: m */
    public final /* synthetic */ String f192230m;

    /* renamed from: n */
    public final /* synthetic */ String f192231n;

    /* renamed from: o */
    public final /* synthetic */ nx4.c f192232o;

    public r4(t4 t4Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, nx4.c cVar) {
        this.f192224d = str;
        this.f192225e = str2;
        this.f192226f = str3;
        this.f192227g = str4;
        this.f192228h = str5;
        this.f192229i = str6;
        this.f192230m = str7;
        this.f192231n = str8;
        this.f192232o = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("key_scene", 1);
        intent.putExtra("key_receiver", this.f192224d);
        intent.putExtra("key_receivertitle", this.f192225e);
        intent.putExtra("key_sendertitle", this.f192226f);
        intent.putExtra("key_sender_des", this.f192227g);
        intent.putExtra("key_receiver_des", this.f192228h);
        intent.putExtra("key_url", this.f192229i);
        intent.putExtra("key_templateid", this.f192230m);
        intent.putExtra("key_sceneid", this.f192231n);
        oq4.l.j(this.f192232o.g(), "wallet_index", ".ui.WalletSendC2CMsgUI", intent, null);
    }
}
