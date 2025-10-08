package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f109791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f109792e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f109793f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(k0 k0Var, String str, int i16) {
        super(0);
        this.f109791d = k0Var;
        this.f109792e = str;
        this.f109793f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        tw4.u7.f(this.f109791d.getContext(), this.f109792e, new a0(this.f109793f));
        return oh5.f0.f319900a;
    }
}
