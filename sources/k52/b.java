package k52;

import com.tencent.mm.view.MMPAGView;
import di5.p;
import hd2.t;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;

/* loaded from: classes3.dex */
public final class b extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f286316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f286317e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Continuation continuation) {
        super(2, continuation);
        this.f286317e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f286317e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f286316d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = this.f286317e;
            dVar.f286320a.d();
            k2 k2Var = k2.f352543a;
            MMPAGView mMPAGView = dVar.f286320a;
            i2[] i2VarArr = i2.f352507d;
            dVar.f286320a.o(nl.f420402a.a(x5.f352688o));
            t tVar = t.f260675a;
            hd2.h hVar = hd2.h.f260638r;
            MMPAGView mMPAGView2 = dVar.f286320a;
            this.f286316d = 1;
            obj = tVar.d(hVar, mMPAGView2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
