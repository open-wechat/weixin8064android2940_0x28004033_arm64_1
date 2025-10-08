package com.tencent.mm.modelbase;

/* loaded from: classes.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f66552d;

    public g3(Runnable runnable) {
        this.f66552d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66552d.run();
    }

    public String toString() {
        return super.toString() + "|tryCallback";
    }
}
