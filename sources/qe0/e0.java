package qe0;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f335867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f335868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f335869g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(u0 u0Var, ArrayList arrayList, String str, Continuation continuation) {
        super(2, continuation);
        this.f335867e = u0Var;
        this.f335868f = arrayList;
        this.f335869g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f335867e, this.f335868f, this.f335869g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335866d;
        u0 u0Var = this.f335867e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f335866d = 1;
            u0.B3(u0Var, this.f335868f, this);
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
        arrayList.add(new i(d1.f335861f, new k(l.f335906h, this.f335869g)));
        this.f335866d = 2;
        u0.A3(u0Var, arrayList, this);
        return f0Var == aVar ? aVar : f0Var;
    }
}
