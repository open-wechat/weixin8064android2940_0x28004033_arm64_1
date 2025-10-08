package com.tencent.mm.ui;

/* loaded from: classes12.dex */
public class ea implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f195431d;

    public ea(y9 y9Var) {
        this.f195431d = y9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y9 y9Var = this.f195431d;
        y9Var.f199259s.getWindow().setFlags(1024, 1024);
        androidx.appcompat.app.b bVar = y9Var.F;
        if (bVar != null) {
            bVar.o();
        }
    }
}
