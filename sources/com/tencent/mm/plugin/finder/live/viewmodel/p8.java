package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q8 f110879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(q8 q8Var) {
        super(1);
        this.f110879d = q8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q8 q8Var = this.f110879d;
        if (zBooleanValue) {
            q8.B3(q8Var, true);
        } else {
            tw4.e1.K(q8Var.getContext(), false, q8Var.getContext().getString(R.string.evc), "", q8Var.getContext().getString(R.string.ed9), q8Var.getContext().getString(R.string.sg), new n8(q8Var), new o8(q8Var), R.color.a_0, 0);
        }
        return oh5.f0.f319900a;
    }
}
