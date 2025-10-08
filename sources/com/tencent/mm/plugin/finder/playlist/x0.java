package com.tencent.mm.plugin.finder.playlist;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(t1 t1Var) {
        super(0);
        this.f115584d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f115584d.f115524a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        return ((Activity) context).getIntent();
    }
}
