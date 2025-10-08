package com.tencent.mm.feature.avatar;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n implements rt.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rt.h0 f62068a;

    public n(rt.h0 h0Var) {
        this.f62068a = h0Var;
    }

    @Override // rt.g0
    public final int a(int i16, int i17) {
        m2.j("MicroMsg.AnyProcessAvatarAttacher", "resultCallback#GetHDHeadImg, errType: " + i16 + ", errCode: " + i17, null);
        ((com.tencent.mm.modelavatar.l0) this.f62068a).c();
        return 0;
    }
}
