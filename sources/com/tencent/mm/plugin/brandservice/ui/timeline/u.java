package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f89146d = r4Var;
        this.f89147e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f89146d.x("BizTimeLineAdTestMode", 0);
        BizTestUI.K6(this.f89147e);
        return oh5.f0.f319900a;
    }
}
