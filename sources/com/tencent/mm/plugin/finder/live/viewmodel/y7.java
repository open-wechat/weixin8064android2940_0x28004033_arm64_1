package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class y7 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ a8 f111075a;

    /* renamed from: b */
    public final /* synthetic */ c75.s0 f111076b;

    /* renamed from: c */
    public final /* synthetic */ z7 f111077c;

    /* renamed from: d */
    public final /* synthetic */ MMSwitchBtn f111078d;

    public y7(a8 a8Var, c75.s0 s0Var, z7 z7Var, MMSwitchBtn mMSwitchBtn) {
        this.f111075a = a8Var;
        this.f111076b = s0Var;
        this.f111077c = z7Var;
        this.f111078d = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        md2.k4 k4Var = md2.k4.f304092a;
        a8 a8Var = this.f111075a;
        boolean zF = k4Var.F(z16, a8Var.f110493d);
        z7 z7Var = this.f111077c;
        if (!zF) {
            z7Var.f111103e.invoke(a8Var, Boolean.valueOf(z16));
            return;
        }
        Context context = this.f111076b.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k4Var.f3(context, a8Var.f110493d, new x7(z7Var, a8Var, z16, this.f111078d));
    }
}
