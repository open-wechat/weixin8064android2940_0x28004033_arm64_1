package com.tencent.mm.ui;

/* loaded from: classes6.dex */
public class fa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y9 f195475d;

    public fa(y9 y9Var) {
        this.f195475d = y9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        androidx.appcompat.app.b bVar = this.f195475d.F;
        if (bVar != null) {
            bVar.L();
        }
    }
}
