package com.tencent.mm.sns_compose.page;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ iu4.t f183060d;

    /* renamed from: e */
    public final /* synthetic */ Context f183061e;

    /* renamed from: f */
    public final /* synthetic */ p1 f183062f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.x0 f183063g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(iu4.t tVar, Context context, p1 p1Var, kotlinx.coroutines.x0 x0Var) {
        super(0);
        this.f183060d = tVar;
        this.f183061e = context;
        this.f183062f = p1Var;
        this.f183063g = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        iu4.t tVar = this.f183060d;
        int i16 = tVar.f272590k & 64;
        Context context = this.f183061e;
        if (i16 > 0) {
            s0.o(context, this.f183062f, this.f183063g, tVar);
        } else {
            kotlin.jvm.internal.o.g(context, "context");
            String snsId = tVar.f272583d;
            kotlin.jvm.internal.o.g(snsId, "snsId");
            m2.j("PlatformOp", "showDetailUI() called with: context = " + context + ", snsId = " + snsId, null);
            lp1.g.f299044a.j("MomentsTogetherHistoryBrowsing", "withFriendDetailCount", snsId, jp1.u.f281700h);
        }
        return oh5.f0.f319900a;
    }
}
