package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f89109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e0 e0Var) {
        super(0);
        this.f89109d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = p1.f89025a;
        String url = this.f89109d.f88863c;
        kotlin.jvm.internal.o.g(url, "url");
        String strL = d.l(url);
        r4 r4Var = (r4) p1.f89028d.d(strL);
        return Long.valueOf(r4Var != null ? r4Var.getLong(strL, 0L) : 0L);
    }
}
