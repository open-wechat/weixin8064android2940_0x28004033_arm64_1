package com.tencent.mm.vending.base;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes15.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Looper f199323a;

    /* renamed from: b, reason: collision with root package name */
    public final Looper f199324b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f199325c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f199326d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f199327e = new byte[0];

    /* renamed from: f, reason: collision with root package name */
    public a0 f199328f;

    public b0(Looper looper, Looper looper2) {
        this.f199323a = looper;
        this.f199324b = looper2;
        this.f199325c = new y(this, looper);
        this.f199326d = new z(this, looper2);
    }

    public final void a(int i16, Object obj) {
        if (Looper.myLooper() != this.f199323a) {
            if (Looper.myLooper() == this.f199324b) {
                Handler handler = this.f199325c;
                handler.sendMessageAtFrontOfQueue(handler.obtainMessage(i16, obj));
                return;
            }
            return;
        }
        a0 a0Var = this.f199328f;
        if (a0Var == null) {
            d65.b.c("Vending.VendingSync", "This call is pointless.", new Object[0]);
            return;
        }
        Vending vending = ((h) a0Var).f199336a;
        d65.b.b("Vending", "%s beforeSynchronize", vending);
        vending.mLoader.a();
        synchronized (this.f199327e) {
            Handler handler2 = this.f199326d;
            handler2.sendMessageAtFrontOfQueue(handler2.obtainMessage(i16, obj));
            try {
                this.f199327e.wait();
            } catch (InterruptedException unused) {
            }
        }
        h hVar = (h) this.f199328f;
        d65.b.b("Vending", "%s afterSynchronize", hVar.f199336a);
        if (hVar.f199336a.mDataChangedCallback != null) {
            z55.d dVar = hVar.f199336a.mDataChangedCallback;
            synchronized (dVar) {
                dVar.x(null);
            }
        }
    }
}
