package xd2;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f422640d;

    /* renamed from: e, reason: collision with root package name */
    public int f422641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f422642f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f422643g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f422644h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ArrayList arrayList, f0 f0Var, com.tencent.mm.modelbase.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f422642f = arrayList;
        this.f422643g = f0Var;
        this.f422644h = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f422642f, this.f422643g, this.f422644h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f422641e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList2 = this.f422642f;
            this.f422640d = arrayList2;
            this.f422641e = 1;
            f0 f0Var = this.f422643g;
            f0Var.getClass();
            th5.n nVar = new th5.n(uh5.f.b(this));
            com.tencent.mm.modelbase.i iVar = this.f422644h;
            iVar.j().K(new e0(f0Var, iVar, nVar));
            Object objA = nVar.a();
            if (objA == aVar) {
                return aVar;
            }
            arrayList = arrayList2;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (ArrayList) this.f422640d;
            ResultKt.throwOnFailure(obj);
        }
        arrayList.add(obj);
        return oh5.f0.f319900a;
    }
}
