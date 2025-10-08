package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c0 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73643a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f73644b;

    public c0(u uVar, int i16) {
        this.f73644b = uVar;
        this.f73643a = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.floatball.n0
    public void a() {
        m2.j("MicroMsg.AppBrandFloatBallLogic", "close, voip, show voip tip, result:%s", Boolean.valueOf(this.f73644b.a(this.f73643a)));
    }
}
