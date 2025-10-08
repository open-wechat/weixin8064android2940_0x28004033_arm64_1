package sl0;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f357075e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f357075e = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f357075e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        am0.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357074d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        f0 f0Var2 = this.f357075e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vl0.i iVar = f0Var2.f357097e;
            if (iVar != null && (dVar = ((vl0.f) iVar).f384197n) != null) {
                boolean zQ = iVar != null ? iVar.q() : false;
                vl0.i iVar2 = f0Var2.f357097e;
                boolean zU = iVar2 != null ? iVar2.u() : false;
                boolean z16 = dVar.f4300c;
                if ((z16 && zU) || (!z16 && zQ)) {
                    vl0.i iVar3 = f0Var2.f357097e;
                    if (iVar3 != null) {
                        this.f357074d = 1;
                        obj = iVar3.r(this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    }
                }
            }
        }
        if (i16 != 1) {
            if (i16 == 2) {
                ResultKt.throwOnFailure(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.f357074d = 2;
        int i17 = f0.f357102v;
        f0Var2.getClass();
        vl0.i iVar4 = ((c) f0Var2).f357097e;
        if ((iVar4 != null ? ((vl0.f) iVar4).f384197n : null) != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("camera_boolean", !r9.f4300c);
            ((g3) f0Var2.f357103u).emit(new oh5.l(em0.g.f222064f, bundle), this);
        }
        return f0Var == aVar ? aVar : f0Var;
    }
}
