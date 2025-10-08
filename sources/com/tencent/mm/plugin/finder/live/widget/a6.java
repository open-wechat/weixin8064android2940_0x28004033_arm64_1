package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f111223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f111224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(c6 c6Var, int i16) {
        super(0);
        this.f111223d = c6Var;
        this.f111224e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        c6 c6Var = this.f111223d;
        c6Var.f111413g = false;
        c6Var.f111410d.invoke(Integer.valueOf(this.f111224e));
        return oh5.f0.f319900a;
    }
}
