package com.tencent.mm.ui.chatting.gallery;

import android.content.Intent;

/* loaded from: classes3.dex */
public class aa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f188797d;

    /* renamed from: e */
    public final /* synthetic */ ba f188798e;

    public aa(ba baVar, Intent intent) {
        this.f188798e = baVar;
        this.f188797d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(this.f188798e.f188820d.f188952b.f189142g.getContext(), "webview", ".ui.tools.WebViewUI", this.f188797d, null);
    }
}
