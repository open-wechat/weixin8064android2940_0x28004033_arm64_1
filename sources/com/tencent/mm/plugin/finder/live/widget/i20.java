package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f112047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i20(k20 k20Var) {
        super(0);
        this.f112047d = k20Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f112047d.f112262a.getContext();
        if (context != null) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(context.getResources().getString(R.string.f47450dh4));
            r1Var.n(context.getResources().getString(R.string.f46425vi));
            r1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
