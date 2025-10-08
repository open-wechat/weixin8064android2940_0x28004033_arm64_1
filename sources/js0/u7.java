package js0;

import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g8 f283762f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(String str, g8 g8Var, Continuation continuation) {
        super(2, continuation);
        this.f283761e = str;
        this.f283762f = g8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u7(this.f283761e, this.f283762f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283760d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ts0.d dVar = ts0.d.f366763a;
            String str = this.f283761e;
            ab abVarD = dVar.d(str);
            if (abVarD == null) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f283762f.f283510d, "deleteWork get info is null " + str, null);
                return f0Var;
            }
            u5.w.c(com.tencent.mm.sdk.platformtools.a3.f181960a).b(str);
            ss0.m.f358584a.a(abVarD.field_work_id);
            dVar.e(str, 4002);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            t7 t7Var = new t7(abVarD, null);
            this.f283760d = 1;
            if (kotlinx.coroutines.l.g(f3Var, t7Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
