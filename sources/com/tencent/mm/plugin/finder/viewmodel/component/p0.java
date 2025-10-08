package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f127334d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var) {
        super(0);
        this.f127334d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f127334d.getIntent().getIntExtra("recommend_scene", 0));
    }
}
