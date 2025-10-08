package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes3.dex */
public final class o6 implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v6 f112686a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f112687b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f112688c;

    public o6(v6 v6Var, boolean z16, View view) {
        this.f112686a = v6Var;
        this.f112687b = z16;
        this.f112688c = view;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        ah0.v.V(new n6(this.f112686a, this.f112687b));
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        ah0.v.V(new m6(this.f112686a, this.f112687b, this.f112688c));
    }
}
