package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f88790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r4 r4Var, BizTestUI bizTestUI) {
        super(0);
        this.f88790d = r4Var;
        this.f88791e = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f88790d.putBoolean("preload_tmpl_always_check_tmpl_ver", true);
        tw4.e1.S(this.f88791e, "enable tmpl always check");
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).v(90);
        return oh5.f0.f319900a;
    }
}
