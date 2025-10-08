package com.tencent.mm.storage;

/* loaded from: classes3.dex */
public class a8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f183232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f183233e;

    public a8(i8 i8Var, long j16, i8 i8Var2) {
        this.f183232d = j16;
        this.f183233e = i8Var2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(this.f183232d, this.f183233e);
    }
}
