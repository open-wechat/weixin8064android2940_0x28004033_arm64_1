package xq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f426461d;

    /* renamed from: e */
    public final /* synthetic */ e1 f426462e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f426463f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(e1 e1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f426462e = e1Var;
        this.f426463f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f426462e, this.f426463f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426461d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = this.f426462e.f426316a;
            this.f426461d = 1;
            obj = p0Var.p(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        e1 e1Var = this.f426462e;
        e1Var.f(lVar != null ? d0.f426285n : e1Var.f426323h ? d0.f426288q : d0.f426280f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "enterImportCrop: after beginAdjustSpatialDesc importPreviewState = " + this.f426462e.f426317b, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        j0 j0Var = new j0(this.f426463f, lVar, null);
        this.f426461d = 2;
        if (kotlinx.coroutines.l.g(f3Var, j0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
