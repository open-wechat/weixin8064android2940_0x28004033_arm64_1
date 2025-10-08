package xq0;

import com.tencent.maas.camstudio.MJCamSpatialDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f426588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f426589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJCamSpatialDesc f426590f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f426591g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(e1 e1Var, MJCamSpatialDesc mJCamSpatialDesc, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f426589e = e1Var;
        this.f426590f = mJCamSpatialDesc;
        this.f426591g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f426589e, this.f426590f, this.f426591g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f426588d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = this.f426589e.f426316a;
            MJCamSpatialDesc mJCamSpatialDesc = this.f426590f;
            this.f426588d = 1;
            obj = p0Var.J(mJCamSpatialDesc, this);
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
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e1 e1Var = this.f426589e;
        e1Var.f(e1Var.f426323h ? d0.f426288q : d0.f426280f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaterialImportHelper", "exitImportCrop: after endAdjustSpatialDesc importPreviewState = " + this.f426589e.f426317b, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        n0 n0Var = new n0(this.f426591g, zBooleanValue, null);
        this.f426588d = 2;
        if (kotlinx.coroutines.l.g(f3Var, n0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
