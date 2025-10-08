package h62;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.jo1;
import wq4.zj1;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f259293d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f259294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj1 f259295f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f259296g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(zj1 zj1Var, t tVar, Continuation continuation) {
        super(2, continuation);
        this.f259295f = zj1Var;
        this.f259296g = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f259295f, this.f259296g, continuation);
        rVar.f259294e = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259293d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f259294e;
            ArrayList arrayList = new ArrayList();
            LinkedList linkedList = this.f259295f.f416061f;
            if (linkedList != null) {
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    arrayList.add(kotlinx.coroutines.l.b(x0Var, null, null, new q((jo1) it5.next(), null), 3, null));
                }
            }
            it = arrayList.iterator();
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f259294e;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            e1 e1Var = (e1) it.next();
            this.f259294e = it;
            this.f259293d = 1;
            if (e1Var.f(this) == aVar) {
                return aVar;
            }
        }
        this.f259296g.D3();
        return f0.f319900a;
    }
}
