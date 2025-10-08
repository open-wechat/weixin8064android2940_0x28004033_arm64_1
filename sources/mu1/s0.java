package mu1;

import com.tencent.mm.modelbase.n1;
import kotlin.Result;
import kotlin.ResultKt;
import rg0.j1;

/* loaded from: classes.dex */
public final class s0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f307067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f307068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f307069f;

    public s0(n1 n1Var, kotlin.jvm.internal.h0 h0Var, kotlinx.coroutines.q qVar) {
        this.f307067d = n1Var;
        this.f307068e = h0Var;
        this.f307069f = qVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1 n1Var2 = this.f307067d;
        if (kotlin.jvm.internal.o.b(n1Var, n1Var2)) {
            j1.n().f345592b.s(n1Var2.getType(), (com.tencent.mm.modelbase.u0) this.f307068e.f292782d);
            kotlinx.coroutines.q qVar = this.f307069f;
            if (i16 == 0 && i17 == 0) {
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(n1Var2));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new r0(i16, i17, str))));
            }
        }
    }
}
