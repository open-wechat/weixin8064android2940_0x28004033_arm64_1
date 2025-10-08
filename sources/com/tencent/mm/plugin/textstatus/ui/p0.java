package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f164229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f164230e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(e1 e1Var, Context context) {
        super(0);
        this.f164229d = e1Var;
        this.f164230e = context;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        e1 e1Var = this.f164229d;
        Object obj = e1Var.T;
        ((r54.e1) obj).T(this.f164230e, e1Var.f163919z);
        u44.c.f369894a.f(false);
        f64.o.g(f64.o.f226133a, this.f164230e, 36L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        return oh5.f0.f319900a;
    }
}
