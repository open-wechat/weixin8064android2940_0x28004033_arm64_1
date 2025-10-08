package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f73294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var) {
        super(0);
        this.f73294d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d0 d0Var = this.f73294d;
        return new v(context, d0Var.f73229a, d0Var.f73230b);
    }
}
