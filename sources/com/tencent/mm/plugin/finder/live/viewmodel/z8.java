package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class z8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o9 f111104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(o9 o9Var) {
        super(0);
        this.f111104d = o9Var;
    }

    @Override // di5.a
    public Object invoke() {
        o9 o9Var = this.f111104d;
        ProgressBar progressBar = o9Var.f110850h;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        o9Var.D3(o9Var.f110858s);
        int i16 = o9Var.f110855p;
        if (i16 != 1 && i16 != 2) {
            md2.k4.f304092a.V2(o9Var.f110857r, o9Var.f110858s, o9Var.f110859t);
        } else if (o9Var.f110863x) {
            ah0.v.T(i16 == 2 ? 2000L : 0L, new y8(o9Var));
        }
        Activity context = o9Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        l8 l8Var = (l8) zVar.a((AppCompatActivity) context).e(l8.class);
        if (l8Var != null) {
            l8Var.C3();
            l8Var.B3();
        }
        return oh5.f0.f319900a;
    }
}
