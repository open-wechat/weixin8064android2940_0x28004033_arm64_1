package com.tencent.tmsqmsp.oaid2;

import java.util.concurrent.TimeUnit;

/* loaded from: classes15.dex */
public class b0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public y f202166a;

    /* renamed from: b, reason: collision with root package name */
    public a0 f202167b;

    public b0(y yVar, a0 a0Var) {
        this.f202166a = yVar;
        this.f202167b = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        a0 a0Var;
        if (this.f202166a == null) {
            return;
        }
        int i16 = 0;
        boolean zC = false;
        do {
            try {
                TimeUnit.MICROSECONDS.sleep(10L);
                zC = this.f202166a.c();
                i16++;
                if (zC) {
                    break;
                }
            } catch (Exception unused) {
            }
        } while (i16 < 30);
        if (!zC || (a0Var = this.f202167b) == null) {
            return;
        }
        a0Var.a(true);
    }
}
