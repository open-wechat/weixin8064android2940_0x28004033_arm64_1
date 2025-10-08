package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x3;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a0 implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p90.e f75018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f75019e;

    public a0(p90.e eVar, com.tencent.mm.ipcinvoker.r rVar) {
        this.f75018d = eVar;
        this.f75019e = rVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        x3.h(new z(this.f75019e, i16, i17));
        s1 s1VarD = j1.d();
        this.f75018d.getClass();
        s1VarD.s(2700, this);
    }
}
