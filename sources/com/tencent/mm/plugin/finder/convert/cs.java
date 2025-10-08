package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;

/* loaded from: classes2.dex */
public final class cs implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f97565e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fs f97566f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f97567g;

    public cs(c75.s0 s0Var, String str, fs fsVar, String str2) {
        this.f97564d = s0Var;
        this.f97565e = str;
        this.f97566f = fsVar;
        this.f97567g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f97564d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.profile.uic.g4 g4Var = (com.tencent.mm.plugin.finder.profile.uic.g4) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.profile.uic.g4.class);
        String str = this.f97565e;
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        this.f97566f.getClass();
        g4Var.O3("music_card", 0, str, context2 instanceof FinderProfileUI ? ((FinderProfileUI) context2).getA() : 0, this.f97567g);
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.profile.uic.g4.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.profile.uic.g4 g4Var2 = (com.tencent.mm.plugin.finder.profile.uic.g4) c1VarA;
        String str2 = this.f97565e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        com.tencent.mm.plugin.finder.profile.uic.g4.P3(g4Var2, "music_play", 0, str2, context2 instanceof FinderProfileUI ? ((FinderProfileUI) context2).getA() : 0, null, 16, null);
    }
}
