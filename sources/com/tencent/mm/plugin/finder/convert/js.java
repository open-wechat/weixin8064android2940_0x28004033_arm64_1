package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class js extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js(c75.s0 s0Var) {
        super(0);
        this.f98133d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String username;
        Context context = this.f98133d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.profile.uic.n2 n2Var = (com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.profile.uic.n2.class);
        return (n2Var == null || (username = n2Var.getUsername()) == null) ? "" : username;
    }
}
