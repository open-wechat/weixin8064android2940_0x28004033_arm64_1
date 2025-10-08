package qe0;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335882d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f335883e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f335884f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f335885g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(u0 u0Var, ArrayList arrayList, String str, Continuation continuation) {
        super(2, continuation);
        this.f335883e = u0Var;
        this.f335884f = arrayList;
        this.f335885g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f335883e, this.f335884f, this.f335885g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335882d;
        u0 u0Var = this.f335883e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f335882d = 1;
            u0.B3(u0Var, this.f335884f, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new i(d1.f335861f, new k(l.f335905g, this.f335885g)));
        this.f335882d = 2;
        u0.A3(u0Var, arrayList, this);
        return f0Var == aVar ? aVar : f0Var;
    }
}
