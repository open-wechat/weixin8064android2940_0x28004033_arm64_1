package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o8 f107533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(o8 o8Var) {
        super(0);
        this.f107533d = o8Var;
    }

    @Override // di5.a
    public Object invoke() {
        o8 o8Var = this.f107533d;
        o8Var.f3734d.setVisibility(0);
        o8Var.f3734d.animate().translationY(0.0f).setDuration(200L).setListener(null).start();
        return oh5.f0.f319900a;
    }
}
