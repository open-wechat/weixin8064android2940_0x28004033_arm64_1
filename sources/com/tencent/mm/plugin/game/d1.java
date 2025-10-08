package com.tencent.mm.plugin.game;

/* loaded from: classes6.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f131030d;

    public d1(i1 i1Var) {
        this.f131030d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1 i1Var = this.f131030d;
        if (i1Var.f131055g) {
            return;
        }
        i1.aa(i1Var);
    }
}
