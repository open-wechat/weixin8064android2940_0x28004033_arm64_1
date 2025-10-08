package ls0;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes15.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f299980e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(f2 f2Var, int i16) {
        super(1);
        this.f299979d = f2Var;
        this.f299980e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2 f2Var = this.f299979d;
        int i16 = this.f299980e;
        try {
            Result.Companion companion = Result.INSTANCE;
            f2Var.f299567e.b(i16);
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return f0Var;
    }
}
