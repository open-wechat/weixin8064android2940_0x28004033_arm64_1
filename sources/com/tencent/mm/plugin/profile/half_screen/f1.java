package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1 f144681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(k1 k1Var) {
        super(0);
        this.f144681d = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.RecommendRemarkSaveUIC", "loading", null);
        k1 k1Var = this.f144681d;
        if (k1Var.f144722e == null) {
            k1Var.f144722e = tw4.e1.P(k1Var.getActivity(), k1Var.getString(R.string.yv), k1Var.getString(R.string.gga), true, true, null);
        }
        return oh5.f0.f319900a;
    }
}
