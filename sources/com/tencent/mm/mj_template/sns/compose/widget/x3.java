package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.Context;

/* loaded from: classes6.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f66208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f66209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f66210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(d5 d5Var, Context context, di5.l lVar) {
        super(1);
        this.f66208d = d5Var;
        this.f66209e = context;
        this.f66210f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((z1.e) obj).f441011a;
        zr0.d dVar = zr0.d.f447202a;
        di5.l lVar = this.f66210f;
        d5 d5Var = this.f66208d;
        dVar.a(d5Var, this.f66209e, new w3(lVar, d5Var));
        return oh5.f0.f319900a;
    }
}
