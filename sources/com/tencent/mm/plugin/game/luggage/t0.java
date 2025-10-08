package com.tencent.mm.plugin.game.luggage;

/* loaded from: classes6.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.o0 f131547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f131548e;

    public t0(zc.o0 o0Var, String str) {
        this.f131547d = o0Var;
        this.f131548e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f131547d.c(new s0(this));
    }
}
