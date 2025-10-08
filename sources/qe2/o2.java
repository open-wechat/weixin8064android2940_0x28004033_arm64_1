package qe2;

import kotlin.Result;

/* loaded from: classes.dex */
public final class o2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f336227a;

    public o2(kotlinx.coroutines.q qVar) {
        this.f336227a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        boolean zD = m82.g.d((com.tencent.mm.modelbase.f) obj);
        kotlinx.coroutines.q qVar = this.f336227a;
        if (zD) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        return oh5.f0.f319900a;
    }
}
