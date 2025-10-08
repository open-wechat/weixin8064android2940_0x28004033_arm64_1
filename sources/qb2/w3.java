package qb2;

import kotlin.Result;
import wq4.al1;

/* loaded from: classes.dex */
public final class w3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f335052a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f335053b;

    public w3(kotlin.jvm.internal.h0 h0Var, kotlinx.coroutines.q qVar) {
        this.f335052a = h0Var;
        this.f335053b = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        qp2.f fVar2 = (qp2.f) this.f335052a.f292782d;
        if (fVar2 != null) {
            fVar2.b();
        }
        int i16 = fVar.f66520a;
        kotlinx.coroutines.q qVar = this.f335053b;
        if (i16 == 0 && fVar.f66521b == 0) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Long.valueOf(((al1) fVar.f66523d).getLong(1))));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(-1L));
        }
        return oh5.f0.f319900a;
    }
}
