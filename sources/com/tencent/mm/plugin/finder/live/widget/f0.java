package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f111736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f111737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context, h0 h0Var) {
        super(0);
        this.f111736d = context;
        this.f111737e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f111736d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) context);
        z3Var.f197543b = new e0(this.f111737e);
        return z3Var;
    }
}
