package kf1;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f289093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(di5.l lVar) {
        super(1);
        this.f289093d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        di5.l lVar = this.f289093d;
        if (zBooleanValue) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(f0Var)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Exception("addToStar failed")))));
        }
        return f0Var;
    }
}
