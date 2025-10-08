package com.tencent.mm.plugin.finder.live.widget;

import org.json.JSONException;
import wq4.gk1;
import wq4.qs3;

/* loaded from: classes3.dex */
public final class p4 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r4 f112781a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qs3 f112782b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gk1 f112783c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f112784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f112785e;

    public p4(r4 r4Var, qs3 qs3Var, gk1 gk1Var, int i16, Integer num) {
        this.f112781a = r4Var;
        this.f112782b = qs3Var;
        this.f112783c = gk1Var;
        this.f112784d = i16;
        this.f112785e = num;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        ah0.v.V(new o4(this.f112781a, this.f112782b, this.f112783c, this.f112784d, this.f112785e));
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) throws JSONException {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h0.Vc((yc2.h0) mVarC, yc2.z2.f434735h, 0, new yc2.g0(i16, i17, str), 2, null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f112781a.f112991d, "onFail " + i16 + ' ' + i17 + ' ' + str, null);
    }
}
