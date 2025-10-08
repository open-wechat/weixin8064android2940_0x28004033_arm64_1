package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f132942d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(e1 e1Var) {
        super(0);
        this.f132942d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        t1.i0 i0Var = this.f132942d.f132931a;
        if (i0Var.size() > 1) {
            i0Var.remove(i0Var.size() - 1);
        }
        return oh5.f0.f319900a;
    }
}
