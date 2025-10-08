package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes9.dex */
public final class z6 implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f142773a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f142774b;

    public z6(kotlin.jvm.internal.h0 h0Var, String str) {
        this.f142773a = h0Var;
        this.f142774b = str;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        this.f142773a.f292782d = com.tencent.mm.sdk.platformtools.x.d0(this.f142774b);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvShareUIC", "downloadImage", null);
    }
}
