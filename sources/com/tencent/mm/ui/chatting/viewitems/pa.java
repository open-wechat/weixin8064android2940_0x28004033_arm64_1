package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;

/* loaded from: classes7.dex */
public class pa implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f192051a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lv2.a f192052b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192053c;

    public pa(i40.d0 d0Var, lv2.a aVar, nx4.c cVar) {
        this.f192051a = d0Var;
        this.f192052b = aVar;
        this.f192053c = cVar;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("ChattingItemAppMsgGameNameCard", "openLiteApp fail %s. fallback to H5", this.f192051a.f266620a);
        lv2.a aVar = this.f192052b;
        if (com.tencent.mm.sdk.platformtools.x8.K0(aVar.f300862f)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", aVar.f300862f);
        oq4.l.j(this.f192053c.g(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("ChattingItemAppMsgGameNameCard", "openLiteApp success %s.", this.f192051a.f266620a);
    }
}
