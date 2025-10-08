package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f89119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f89120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f89119d = r4Var;
        this.f89120e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f89119d.putBoolean("preload_tmpl_test_noredir", true);
        tw4.e1.S(this.f89120e, "disable re-direct");
        return oh5.f0.f319900a;
    }
}
