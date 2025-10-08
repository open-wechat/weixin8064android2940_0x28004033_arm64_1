package com.tencent.mm.plugin.finder.live.plugin;

import wq4.d62;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f108602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f108603e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(n0 n0Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f108602d = n0Var;
        this.f108603e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        com.tencent.mm.sdk.platformtools.m2.s("FinderLiveAdVideoPlugin", "loadStartupVideo come complete.", null);
        d62 d62Var = (d62) this.f108603e.f292782d;
        if (d62Var == null || (string = d62Var.getString(0)) == null) {
            string = "";
        }
        n0 n0Var = this.f108602d;
        n0Var.w1(string, true);
        hv hvVar = (hv) n0Var.W0(hv.class);
        if (hvVar != null) {
            hvVar.s1();
        }
        return oh5.f0.f319900a;
    }
}
