package rg2;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f345731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f345732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f345733f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t2 f345734g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(ArrayList arrayList, ArrayList arrayList2, t2 t2Var, Continuation continuation) {
        super(2, continuation);
        this.f345732e = arrayList;
        this.f345733f = arrayList2;
        this.f345734g = t2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f345732e, this.f345733f, this.f345734g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f345731d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = this.f345732e;
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = this.f345733f;
                if (arrayList2.size() > 0) {
                    this.f345731d = 1;
                    if (t2.C3(this.f345734g, arrayList2, arrayList, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
