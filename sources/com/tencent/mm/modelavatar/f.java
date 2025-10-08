package com.tencent.mm.modelavatar;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class f implements rt.g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f66338a;

    public f(l0 l0Var) {
        this.f66338a = l0Var;
    }

    @Override // rt.g0
    public int a(int i16, int i17) {
        this.f66338a.c();
        m2.j("MicroMsg.AvatarLogic", "getHDHeadImage onSceneEnd: errType=%d, errCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        return 0;
    }
}
