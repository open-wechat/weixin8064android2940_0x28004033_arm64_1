package com.tencent.mm.booter;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f60419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f60420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f60421f;

    public e1(int i16, long j16, String str) {
        this.f60419d = i16;
        this.f60420e = j16;
        this.f60421f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w1 w1Var = w1.f60676a;
        LinkedList linkedListD = w1Var.d();
        int i16 = this.f60419d;
        long j16 = this.f60420e;
        String str = this.f60421f;
        synchronized (linkedListD) {
            ph5.h0.A(w1Var.d(), new d1(i16, j16, str));
        }
    }
}
