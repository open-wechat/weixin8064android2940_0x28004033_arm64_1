package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89163e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f89162d = r4Var;
        this.f89163e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4Var = this.f89162d;
        r4Var.x("BizTimeLineAdTestMode", 1);
        r4Var.x("BizTimeLineAdMockType", 0);
        BizTestUI.K6(this.f89163e);
        return oh5.f0.f319900a;
    }
}
