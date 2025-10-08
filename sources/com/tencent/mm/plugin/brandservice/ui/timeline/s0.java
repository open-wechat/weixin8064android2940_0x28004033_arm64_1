package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(BizTestUI bizTestUI) {
        super(0);
        this.f89140d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarH = r4.H("_webview_web_prefetcher_test_info");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        r4VarH.d();
        tw4.e1.S(this.f89140d, "clear prefetch report kv");
        return oh5.f0.f319900a;
    }
}
