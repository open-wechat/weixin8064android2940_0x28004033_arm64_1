package pv;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class l0 implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ r0 f330913d;

    public l0(r0 r0Var) {
        this.f330913d = r0Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ah0.v.V(new j0(this));
        if (z16) {
            r0 r0Var = this.f330913d;
            kotlinx.coroutines.l.d(r0Var.f330984d, null, null, new k0(r0Var, f17, f16, null), 3, null);
            return true;
        }
        r0 r0Var2 = this.f330913d;
        synchronized (this) {
            Result.Companion companion = Result.INSTANCE;
            r0Var2.f330982b = Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Location failed"))));
            di5.l lVar = r0Var2.f330983c;
            if (lVar != null) {
                Result result = r0Var2.f330982b;
                kotlin.jvm.internal.o.d(result);
                lVar.invoke(result);
            }
            r0Var2.f330983c = null;
        }
        return false;
    }
}
