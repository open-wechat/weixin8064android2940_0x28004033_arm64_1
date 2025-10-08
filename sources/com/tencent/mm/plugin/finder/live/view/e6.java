package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f109909d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f109909d.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
