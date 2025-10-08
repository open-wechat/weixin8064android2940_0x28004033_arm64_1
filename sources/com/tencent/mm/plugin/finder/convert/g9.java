package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalVideoDrawerUIC;

/* loaded from: classes2.dex */
public final class g9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97843d;

    public g9(c75.s0 s0Var) {
        this.f97843d = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f97843d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = (FinderHorizontalVideoDrawerUIC) zVar.a((AppCompatActivity) context).e(FinderHorizontalVideoDrawerUIC.class);
        if (finderHorizontalVideoDrawerUIC != null) {
            finderHorizontalVideoDrawerUIC.I3(s0Var);
        }
    }
}
