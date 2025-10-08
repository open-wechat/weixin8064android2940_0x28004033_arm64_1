package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f88826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var) {
        super(0);
        this.f88826d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str = (String) ((oh5.n) this.f88826d.f88867e).getValue();
        kotlin.jvm.internal.o.g(str, "<this>");
        r6 r6VarC = d.c(p1.f89029e, str);
        return Integer.valueOf(r6VarC != null ? (int) r6VarC.z() : 0);
    }
}
