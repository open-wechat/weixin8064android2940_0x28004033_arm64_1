package n11;

import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f308158d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(kotlinx.coroutines.q qVar) {
        super(1);
        this.f308158d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f308158d;
        if (rVar.m()) {
            if (j1.a()) {
                rVar.resumeWith(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue)));
            } else {
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new nt0.c())));
            }
        }
        return f0.f319900a;
    }
}
