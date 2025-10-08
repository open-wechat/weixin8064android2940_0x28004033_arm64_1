package com.tencent.mm.pluginsdk.ui.chat;

import android.app.Activity;

/* loaded from: classes3.dex */
public final class x6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(n7 n7Var) {
        super(0);
        this.f180328d = n7Var;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f180328d;
        Activity activityF = n7Var.f();
        kotlin.jvm.internal.o.f(activityF, "getContext(...)");
        return new w9(activityF, n7Var.i(), new w6(n7Var), 4);
    }
}
