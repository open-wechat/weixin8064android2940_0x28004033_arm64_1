package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class r1 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f117270b;

    public r1(x1 x1Var) {
        this.f117270b = x1Var;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        x1 x1Var = this.f117270b;
        sf2.j5 j5Var = (sf2.j5) ph5.n0.Y(x1Var.B3(), i16);
        if (j5Var == null) {
            return 6;
        }
        Activity context = x1Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return 6 / ((FinderProfileAllLayoutUIC) zVar.a((AppCompatActivity) context).a(FinderProfileAllLayoutUIC.class)).F3(j5Var.getClass());
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
