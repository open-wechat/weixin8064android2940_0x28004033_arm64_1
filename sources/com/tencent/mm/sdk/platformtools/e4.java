package com.tencent.mm.sdk.platformtools;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes6.dex */
public class e4 extends q3 {

    /* renamed from: f */
    public static int f182043f;

    /* renamed from: a */
    public final int f182044a;

    /* renamed from: b */
    public final boolean f182045b;

    /* renamed from: c */
    public long f182046c;

    /* renamed from: d */
    public boolean f182047d;

    /* renamed from: e */
    public d4 f182048e;

    public e4(d4 d4Var, boolean z16) {
        this.f182046c = 0L;
        this.f182047d = false;
        this.f182048e = d4Var;
        this.f182044a = b();
        this.f182045b = z16;
        if (Thread.currentThread().getName().equals("initThread") || "initThread".equals(ee5.b.e())) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.MTimerHandler", "MTimerHandler can not init handler with initThread, stack %s", new c4());
        }
    }

    public static int b() {
        if (f182043f >= 8192) {
            f182043f = 0;
        }
        int i16 = f182043f + 1;
        f182043f = i16;
        return i16;
    }

    public void c(long j16, long j17) {
        this.f182046c = j17;
        d();
        this.f182047d = false;
        sendEmptyMessageDelayed(this.f182044a, j16);
    }

    public void d() {
        removeMessages(this.f182044a);
        this.f182047d = true;
    }

    public boolean e() {
        return this.f182047d || !hasMessages(this.f182044a);
    }

    public void finalize() throws Throwable {
        d();
        super.finalize();
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        d4 d4Var;
        int i16 = message.what;
        int i17 = this.f182044a;
        if (i16 == i17 && (d4Var = this.f182048e) != null && d4Var.onTimerExpired() && this.f182045b && !this.f182047d) {
            sendEmptyMessageDelayed(i17, this.f182046c);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public String toString() {
        if (this.f182048e == null) {
            return "MTimerHandler(" + getClass().getName() + "){mCallBack = null}";
        }
        return "MTimerHandler(" + getClass().getName() + "){mCallBack = " + this.f182048e.getClass().getName() + "}";
    }

    public e4(Looper looper, d4 d4Var, boolean z16) {
        super(looper);
        this.f182046c = 0L;
        this.f182047d = false;
        this.f182048e = d4Var;
        this.f182044a = b();
        this.f182045b = z16;
        if (Thread.currentThread().getName().equals("initThread") || "initThread".equals(ee5.b.e())) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.MTimerHandler", "MTimerHandler can not init handler with initThread, stack %s", new c4());
        }
    }

    public e4(String str, d4 d4Var, boolean z16) {
        super(str);
        this.f182046c = 0L;
        this.f182047d = false;
        this.f182048e = d4Var;
        this.f182044a = b();
        this.f182045b = z16;
    }

    public e4(ee5.b bVar, d4 d4Var, boolean z16) {
        super(bVar);
        this.f182046c = 0L;
        this.f182047d = false;
        this.f182048e = d4Var;
        this.f182044a = b();
        this.f182045b = z16;
    }
}
