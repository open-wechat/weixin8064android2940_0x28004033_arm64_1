package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f89173d = r4Var;
        this.f89174e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f89173d.y("BizLastExposeAdTime", 0L);
        bu0.x2.aa().x0();
        BizTestUI.K6(this.f89174e);
        return oh5.f0.f319900a;
    }
}
