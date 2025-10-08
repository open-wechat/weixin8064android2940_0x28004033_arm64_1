package com.tencent.mm.app;

/* loaded from: classes9.dex */
public class o6 implements z3 {

    /* renamed from: d */
    public final /* synthetic */ r6 f50980d;

    public o6(r6 r6Var) {
        this.f50980d = r6Var;
    }

    @Override // com.tencent.mm.app.z3
    public void a(Thread thread, String str, Throwable th6) {
        ((p6) this.f50980d.f51157e).uncaughtException(thread, th6);
    }

    @Override // com.tencent.mm.app.z3
    public void e(int i16, String str) {
    }
}
