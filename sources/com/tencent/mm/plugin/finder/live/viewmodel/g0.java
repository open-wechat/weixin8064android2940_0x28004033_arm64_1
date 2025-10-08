package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import wq4.fv0;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a1 f110657d;

    /* renamed from: e */
    public final /* synthetic */ fv0 f110658e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(a1 a1Var, fv0 fv0Var) {
        super(1);
        this.f110657d = a1Var;
        this.f110658e = fv0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a1 a1Var = this.f110657d;
        if (zBooleanValue) {
            AppCompatActivity activity = a1Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            tb2.e eVar = ((u) d05.z.f207384a.a(activity).a(u.class)).f110966e;
            if (ph5.z.E(new Integer[]{1, 5}, Integer.valueOf(this.f110658e.getInteger(0)))) {
                ((zd2.v0) eVar.a(zd2.v0.class)).f444219s5 = true;
            }
            a1Var.O3();
        } else {
            Activity context = a1Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((w7) zVar.a((AppCompatActivity) context).a(w7.class)).K3();
        }
        return oh5.f0.f319900a;
    }
}
