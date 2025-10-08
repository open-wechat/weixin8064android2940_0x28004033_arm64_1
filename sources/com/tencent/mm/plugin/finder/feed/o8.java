package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s8 f102769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(s8 s8Var) {
        super(0);
        this.f102769d = s8Var;
    }

    @Override // di5.a
    public Object invoke() {
        s8 s8Var = this.f102769d;
        di5.p pVar = s8Var.C;
        if (pVar != null) {
            pVar.invoke(-4036, s8Var.f101370d.getResources().getString(R.string.f7n));
        }
        return oh5.f0.f319900a;
    }
}
