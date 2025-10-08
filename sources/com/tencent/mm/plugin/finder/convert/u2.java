package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f98971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f98973f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(kotlin.jvm.internal.c0 c0Var, c75.s0 s0Var, sf2.y0 y0Var) {
        super(2);
        this.f98971d = c0Var;
        this.f98972e = s0Var;
        this.f98973f = y0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).longValue();
        long jLongValue = ((Number) obj2).longValue();
        kotlin.jvm.internal.c0 c0Var = this.f98971d;
        if (!c0Var.f292771d) {
            c0Var.f292771d = true;
            Context context = this.f98972e.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(fk2.r.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            sf2.y0 y0Var = this.f98973f;
            ((fk2.r) c1VarA).L3(y0Var.f355659d.field_feedId, y0Var, jLongValue);
        }
        return oh5.f0.f319900a;
    }
}
