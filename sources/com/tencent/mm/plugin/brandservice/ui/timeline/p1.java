package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88807d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(BizTestUI bizTestUI) {
        super(0);
        this.f88807d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        BizTestUI bizTestUI = this.f88807d;
        boolean z16 = !bizTestUI.f.getBoolean("BizTimeLineKeepPoseEnableForDebug", true);
        r4 r4Var = bizTestUI.f;
        r4Var.C("BizTimeLineKeepPoseEnableForDebug", z16);
        r4Var.getClass();
        BizTestUI.K6(bizTestUI);
        return oh5.f0.f319900a;
    }
}
