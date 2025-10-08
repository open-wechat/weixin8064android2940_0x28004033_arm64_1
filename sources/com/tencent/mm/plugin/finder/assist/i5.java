package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import wq4.sf2;
import wq4.vf2;

/* loaded from: classes.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q52.u0 f96762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f96763e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f96764f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f96765g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f96766h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(q52.u0 u0Var, String str, String str2, Activity activity, int i16) {
        super(0);
        this.f96762d = u0Var;
        this.f96763e = str;
        this.f96764f = str2;
        this.f96765g = activity;
        this.f96766h = i16;
    }

    @Override // di5.a
    public Object invoke() {
        Context context;
        sf2 sf2Var;
        WeakReference weakReference = m5.f96904c;
        q52.u0 u0Var = this.f96762d;
        if (weakReference == null || (context = (Context) weakReference.get()) == null) {
            context = u0Var.f333282a;
        }
        Context context2 = context;
        kotlin.jvm.internal.o.d(context2);
        m5 m5Var = m5.f96902a;
        String exportId = this.f96763e;
        kotlin.jvm.internal.o.f(exportId, "$exportId");
        String nonceId = this.f96764f;
        kotlin.jvm.internal.o.f(nonceId, "$nonceId");
        vf2 vf2Var = u0Var.f333298q;
        if (vf2Var != null) {
            sf2 sf2Var2 = new sf2();
            sf2Var2.getList(0).add(Integer.valueOf(vf2Var.getInteger(0)));
            sf2Var = sf2Var2;
        } else {
            sf2Var = null;
        }
        m5.c(m5Var, context2, 0L, exportId, nonceId, sf2Var, new h5(this.f96765g, exportId, this.f96766h), 2, null);
        return oh5.f0.f319900a;
    }
}
