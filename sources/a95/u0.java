package a95;

import android.util.SparseArray;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ a1 f1952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f1952d = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f1952d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u0 u0Var = (u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a1 a1Var = this.f1952d;
        SparseArray sparseArray = a1Var.f1833w;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            sparseArray.keyAt(i16);
            ((u) sparseArray.valueAt(i16)).f1950a.release();
        }
        a1Var.f1833w.clear();
        a1Var.f1825o.a();
        return oh5.f0.f319900a;
    }
}
