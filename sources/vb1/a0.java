package vb1;

import kotlin.Result;

/* loaded from: classes8.dex */
public final class a0 implements ib1.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f380743a;

    public a0(kotlinx.coroutines.q qVar) {
        this.f380743a = qVar;
    }

    @Override // ib1.k
    public void a(ib1.j checkReturn) {
        kotlin.jvm.internal.o.g(checkReturn, "checkReturn");
        kotlinx.coroutines.q qVar = this.f380743a;
        if (((kotlinx.coroutines.r) qVar).m()) {
            qVar.resumeWith(Result.m311constructorimpl(checkReturn));
        }
    }

    @Override // ib1.k
    public void b(int i16) {
    }
}
