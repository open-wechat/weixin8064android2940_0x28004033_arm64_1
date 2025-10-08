package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class q1 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.q f192140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f192141b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192142c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f192143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192144e;

    public q1(rn0.q qVar, View view, nx4.c cVar, a0 a0Var, com.tencent.mm.storage.i8 i8Var) {
        this.f192140a = qVar;
        this.f192141b = view;
        this.f192142c = cVar;
        this.f192143d = a0Var;
        this.f192144e = i8Var;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() throws JSONException {
        rg0.j1.u().d().w(147457, Long.valueOf(nt0.w1.k() & (-8388609)));
        i1.d(this.f192140a, this.f192141b, this.f192142c, this.f192143d, this.f192144e);
    }
}
