package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100764d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(b7 b7Var) {
        super(0);
        this.f100764d = b7Var;
    }

    @Override // di5.a
    public Object invoke() {
        b7 b7Var = this.f100764d;
        qp2.f fVar = b7Var.f100504y0;
        if (fVar != null) {
            fVar.b();
        }
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(b7Var.f100473d);
        b4Var.d(R.string.eo9);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
