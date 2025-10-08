package com.tencent.mm.plugin.brandservice.ui.timeline;

import tw4.u7;

/* loaded from: classes.dex */
public final class o implements com.tencent.mm.plugin.webview.ui.tools.widget.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88789a;

    public o(BizTestUI bizTestUI) {
        this.f88789a = bizTestUI;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.n
    public boolean a(String str) {
        u7.makeText(this.f88789a.getContext(), "menu click", 0).show();
        return false;
    }
}
