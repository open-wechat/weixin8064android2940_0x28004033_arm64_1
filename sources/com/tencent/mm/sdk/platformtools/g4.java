package com.tencent.mm.sdk.platformtools;

/* loaded from: classes11.dex */
public class g4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f182091d;

    public g4(o4 o4Var) {
        this.f182091d = o4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f182091d) {
            o4.a(this.f182091d);
        }
    }
}
