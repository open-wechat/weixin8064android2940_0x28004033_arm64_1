package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f112593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f112594e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(v6 v6Var, boolean z16) {
        super(0);
        this.f112593d = v6Var;
        this.f112594e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        v6 v6Var = this.f112593d;
        zd2.v0 v0Var = (zd2.v0) v6Var.H.a(zd2.v0.class);
        tb2.e eVar = v6Var.H;
        v0Var.Y6(((zd2.v0) eVar.a(zd2.v0.class)).f444195p);
        ((zd2.e6) eVar.a(zd2.e6.class)).f443754i.postValue(Boolean.valueOf(this.f112594e));
        return oh5.f0.f319900a;
    }
}
