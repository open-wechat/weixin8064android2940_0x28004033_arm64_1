package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f89152d = r4Var;
        this.f89153e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f89152d.x("BizTimeLineAdTestMode", 2);
        BizTestUI.K6(this.f89153e);
        return oh5.f0.f319900a;
    }
}
