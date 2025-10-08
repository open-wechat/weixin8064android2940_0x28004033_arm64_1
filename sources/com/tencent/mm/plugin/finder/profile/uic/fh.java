package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class fh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh(FinderProfileTabUIC finderProfileTabUIC) {
        super(0);
        this.f116775d = finderProfileTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileTabUIC finderProfileTabUIC = this.f116775d;
        if (!finderProfileTabUIC.m4(5)) {
            Activity context = finderProfileTabUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
            if (n2Var != null) {
                n2Var.B3(11732, 4, 5);
            }
            rg0.j1.d().a(11732, new eh(finderProfileTabUIC));
            finderProfileTabUIC.q4();
        }
        return oh5.f0.f319900a;
    }
}
