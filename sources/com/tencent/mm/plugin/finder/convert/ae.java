package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;

/* loaded from: classes2.dex */
public final class ae extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97370d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(c75.s0 s0Var) {
        super(0);
        this.f97370d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f97370d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderSpeedControlUIC finderSpeedControlUIC = (FinderSpeedControlUIC) zVar.a((AppCompatActivity) context).e(FinderSpeedControlUIC.class);
        if (finderSpeedControlUIC != null) {
            finderSpeedControlUIC.N3(s0Var);
        }
        return oh5.f0.f319900a;
    }
}
