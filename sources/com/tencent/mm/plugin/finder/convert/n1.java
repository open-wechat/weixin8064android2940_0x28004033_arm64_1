package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f98369e;

    public n1(c75.s0 s0Var, String str) {
        this.f98368d = s0Var;
        this.f98369e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f98368d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.profile.uic.g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.profile.uic.g4.P3((com.tencent.mm.plugin.finder.profile.uic.g4) c1VarA, "draft", 0, this.f98369e, 0, null, 24, null);
    }
}
