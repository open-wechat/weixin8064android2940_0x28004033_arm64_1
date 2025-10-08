package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f132908d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f132909e;

    public z0(c1 c1Var, boolean z16) {
        this.f132909e = c1Var;
        this.f132908d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f132909e;
        c1Var.h(c1Var.f132815i, this.f132908d);
    }
}
