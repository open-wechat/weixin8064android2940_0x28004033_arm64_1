package com.tencent.mm.plugin.voip.model;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;

/* loaded from: classes13.dex */
public class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f166737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f166738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f166739f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f166740g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f166741h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f166742i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i2 f166743m;

    public q2(i2 i2Var, long j16, Context context, Intent intent, int i16, boolean z16, String str) {
        this.f166743m = i2Var;
        this.f166737d = j16;
        this.f166738e = context;
        this.f166739f = intent;
        this.f166740g = i16;
        this.f166741h = z16;
        this.f166742i = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).sa(String.valueOf(this.f166737d), 2, 1);
        bd4.c1 c1Var = this.f166743m.f166597x;
        long j16 = this.f166737d;
        int i16 = this.f166740g;
        boolean z16 = this.f166741h;
        c1Var.getClass();
        Context context = this.f166738e;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = this.f166739f;
        kotlin.jvm.internal.o.g(intent, "intent");
        String toUser = this.f166742i;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        bd4.y.y(c1Var, context, intent, j16, i16, z16, toUser, false, 0, 192, null);
    }
}
