package com.tencent.mm.plugin.appbrand.widget;

import android.view.View;

/* loaded from: classes8.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f85878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f85879e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d0 d0Var, h hVar) {
        super(1);
        this.f85878d = d0Var;
        this.f85879e = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        if (view != null) {
            d0 d0Var = this.f85878d;
            view.setLayoutParams(d0Var.c());
            h hVar = this.f85879e;
            hVar.f85883a.f70485u1.C();
            hVar.f85883a.f70485u1.z(view, d0Var.a());
            hVar.a();
            hVar.e();
        }
        return oh5.f0.f319900a;
    }
}
