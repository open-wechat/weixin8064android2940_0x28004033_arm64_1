package qe0;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f335899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f335900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f335901g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(u0 u0Var, ArrayList arrayList, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f335899e = u0Var;
        this.f335900f = arrayList;
        this.f335901g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f335899e, this.f335900f, this.f335901g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335898d;
        u0 u0Var = this.f335899e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f335898d = 1;
            u0.B3(u0Var, this.f335900f, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        k kVar = this.f335901g;
        if (kVar != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new i(d1.f335860e, kVar));
            this.f335898d = 2;
            u0.A3(u0Var, arrayList, this);
            if (f0Var == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
