package ld2;

import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f297842d;

    /* renamed from: e, reason: collision with root package name */
    public Object f297843e;

    /* renamed from: f, reason: collision with root package name */
    public int f297844f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e1 f297845g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(e1 e1Var, Continuation continuation) {
        super(2, continuation);
        this.f297845g = e1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f297845g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        e1 e1Var;
        Object obj2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f297844f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e1 e1Var2 = this.f297845g;
            kotlinx.coroutines.sync.d dVar = e1Var2.f297604j;
            this.f297842d = dVar;
            this.f297843e = e1Var2;
            this.f297844f = 1;
            kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar;
            if (kVar.b(null, this) == aVar) {
                return aVar;
            }
            e1Var = e1Var2;
            obj2 = kVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e1Var = (e1) this.f297843e;
            Object obj3 = (kotlinx.coroutines.sync.d) this.f297842d;
            ResultKt.throwOnFailure(obj);
            obj2 = obj3;
        }
        try {
            ((LinkedHashMap) e1Var.f297603i).clear();
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            throw th6;
        }
    }
}
