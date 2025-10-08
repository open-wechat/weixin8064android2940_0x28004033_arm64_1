package j1;

import kotlin.Result;

/* loaded from: classes12.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a4 f275757d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(a4 a4Var) {
        super(0);
        this.f275757d = a4Var;
    }

    @Override // di5.a
    public Object invoke() {
        kotlinx.coroutines.q qVarS;
        a4 a4Var = this.f275757d;
        synchronized (a4Var.f275537d) {
            qVarS = a4Var.s();
            if (((n3) ((kotlinx.coroutines.flow.g3) a4Var.f275548o).getValue()).compareTo(n3.ShuttingDown) <= 0) {
                throw kotlinx.coroutines.d2.a("Recomposer shutdown; frame clock awaiter will never resume", a4Var.f275539f);
            }
        }
        if (qVarS != null) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVarS).resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
        return oh5.f0.f319900a;
    }
}
