package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88740d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(BizTestUI bizTestUI) {
        super(0);
        this.f88740d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        r4.H("__webview_command").x("prefetchTestMode", 0);
        BizTestUI.K6(this.f88740d);
        return oh5.f0.f319900a;
    }
}
