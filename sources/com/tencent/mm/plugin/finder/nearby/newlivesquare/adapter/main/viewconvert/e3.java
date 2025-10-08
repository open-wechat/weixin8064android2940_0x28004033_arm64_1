package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import wq4.az1;
import wq4.h40;

/* loaded from: classes2.dex */
public final class e3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f114720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i3 f114721b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f114722c;

    public e3(Context context, i3 i3Var, String str) {
        this.f114720a = context;
        this.f114721b = i3Var;
        this.f114722c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 != 0 || fVar.f66521b != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("NoticeOfSpecialColumnConvert", "Cgi receiveConcertTicket failed errType: " + fVar.f66520a + ", errMsg: " + fVar.f66522c + ", errCode: " + fVar.f66521b, null);
            return f0Var;
        }
        h40 h40Var = (h40) ((az1) fVar.f66523d).getCustom(1);
        if (h40Var == null) {
            return null;
        }
        Context context = this.f114720a;
        String str = this.f114722c;
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        s00.x0.Ib((s00.x0) mVarC, context, h40Var, this.f114721b.f114807e, str, null, 16, null);
        return f0Var;
    }
}
