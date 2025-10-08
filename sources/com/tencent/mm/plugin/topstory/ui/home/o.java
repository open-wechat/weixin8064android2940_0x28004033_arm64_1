package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Context;
import pp2.f5;
import wq4.yw3;

/* loaded from: classes9.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f165074e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yw3 f165075f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f165076g;

    public o(j jVar, String str, Context context, yw3 yw3Var) {
        this.f165076g = jVar;
        this.f165073d = str;
        this.f165074e = context;
        this.f165075f = yw3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f165073d;
        j jVar = this.f165076g;
        jVar.Q = j.a(jVar, str);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Context context = this.f165074e;
        yw3 yw3Var = this.f165075f;
        a1Var.F(context, yw3Var.getString(0), yw3Var.getString(1), yw3Var.getString(2), yw3Var.getString(3));
    }
}
