package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class oe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ qe f164228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(qe qeVar) {
        super(0);
        this.f164228d = qeVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f164228d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(y44.j.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return Integer.valueOf(((Number) ((oh5.n) ((y44.j) c1VarA).f429758e).getValue()).intValue());
    }
}
