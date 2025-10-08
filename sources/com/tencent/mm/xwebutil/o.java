package com.tencent.mm.xwebutil;

/* loaded from: classes6.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f201485d;

    public o(p pVar) {
        this.f201485d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f201485d;
        if (q.b(pVar.f201488e)) {
            r rVar = q.f201492a;
            q.c(rVar.f201499e, rVar.f201507m, 0, rVar.a(), pVar.f201489f);
        }
    }
}
