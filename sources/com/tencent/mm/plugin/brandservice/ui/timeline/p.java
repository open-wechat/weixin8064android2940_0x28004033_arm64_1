package com.tencent.mm.plugin.brandservice.ui.timeline;

import tw4.u7;

/* loaded from: classes.dex */
public final class p implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88805d;

    public p(BizTestUI bizTestUI) {
        this.f88805d = bizTestUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        u7.makeText(this.f88805d.getContext(), "menu dismiss", 0).show();
    }
}
