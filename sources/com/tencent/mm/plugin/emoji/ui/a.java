package com.tencent.mm.plugin.emoji.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f92486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f92487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f92488f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f92489g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseEmojiStoreUI f92490h;

    public a(BaseEmojiStoreUI baseEmojiStoreUI, String str, String str2, String str3, String str4) {
        this.f92490h = baseEmojiStoreUI;
        this.f92486d = str;
        this.f92487e = str2;
        this.f92488f = str3;
        this.f92489g = str4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = this.f92486d;
        String str2 = this.f92487e;
        String str3 = this.f92488f;
        String str4 = this.f92489g;
        BaseEmojiStoreUI baseEmojiStoreUI = this.f92490h;
        baseEmojiStoreUI.getClass();
        baseEmojiStoreUI.E = new du1.l(str, str2, str3, null, str4);
        baseEmojiStoreUI.getClass();
        rg0.j1.n().f345592b.g(baseEmojiStoreUI.E);
        String str5 = this.f92486d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.BaseEmojiStoreUI", "Retry doScene ExchangeEmotionPackNetScene productId:%s", str5);
        baseEmojiStoreUI.i7(str5, 0);
    }
}
