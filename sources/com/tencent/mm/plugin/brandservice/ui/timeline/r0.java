package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f89125d = r4Var;
        this.f89126e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f89125d.remove("preload_tmpl_test_noredir");
        tw4.e1.S(this.f89126e, "enable re-direct");
        return oh5.f0.f319900a;
    }
}
