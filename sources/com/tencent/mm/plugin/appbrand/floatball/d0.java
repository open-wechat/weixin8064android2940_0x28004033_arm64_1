package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d0 implements k1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f73656b;

    public d0(u uVar, int i16) {
        this.f73656b = uVar;
        this.f73655a = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.floatball.k1
    public void a() {
        m2.j("MicroMsg.AppBrandFloatBallLogic", "close, voip1v1, show voip tip, result:%s", Boolean.valueOf(this.f73656b.a(this.f73655a)));
    }
}
