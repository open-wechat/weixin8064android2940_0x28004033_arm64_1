package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class q8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s8 f102949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(s8 s8Var) {
        super(0);
        this.f102949d = s8Var;
    }

    @Override // di5.a
    public Object invoke() {
        s8 s8Var = this.f102949d;
        r0 r0Var = s8Var.f101373g;
        v8 v8Var = r0Var instanceof v8 ? (v8) r0Var : null;
        if (v8Var != null) {
            String str = s8Var.I;
            if (str == null) {
                str = "";
            }
            v8Var.w(true, false, str, null);
        }
        return oh5.f0.f319900a;
    }
}
