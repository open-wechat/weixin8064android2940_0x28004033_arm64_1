package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;

/* loaded from: classes7.dex */
public class tj implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf0.g f192720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192721b;

    public tj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, lf0.g gVar) {
        this.f192721b = chattingItemDyeingTemplate;
        this.f192720a = gVar;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "OpenLiteApp fail", null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f192720a.optString("default_url"));
        oq4.l.j(this.f192721b.f190419s.g(), "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemDyeingTemplate", "OpenLiteApp success", null);
    }
}
