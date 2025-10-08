package com.tencent.mm.plugin.downloader.model;

import android.content.Context;

/* loaded from: classes9.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ os1.a f91743d;

    /* renamed from: e */
    public final /* synthetic */ int f91744e;

    /* renamed from: f */
    public final /* synthetic */ Context f91745f;

    /* renamed from: g */
    public final /* synthetic */ boolean f91746g;

    /* renamed from: h */
    public final /* synthetic */ r0 f91747h;

    public p0(r0 r0Var, os1.a aVar, int i16, Context context, boolean z16) {
        this.f91747h = r0Var;
        this.f91743d = aVar;
        this.f91744e = i16;
        this.f91745f = context;
        this.f91746g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.network.s sVar;
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        if (s1Var == null || (sVar = s1Var.f66669d) == null) {
            return;
        }
        new com.tencent.mm.modelsimple.o1(this.f91743d.field_packageName, this.f91744e).doScene(sVar, new o0(this));
    }
}
