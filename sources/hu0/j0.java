package hu0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f264988d;

    /* renamed from: e */
    public Object f264989e;

    /* renamed from: f */
    public int f264990f;

    /* renamed from: g */
    public final /* synthetic */ dm.l f264991g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f264992h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(dm.l lVar, WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f264991g = lVar;
        this.f264992h = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f264991g, this.f264992h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264990f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dm.l lVar = this.f264991g;
            this.f264988d = lVar;
            WeakReference weakReference = this.f264992h;
            this.f264989e = weakReference;
            this.f264990f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            v vVarCa = c3.Ca();
            kotlinx.coroutines.flow.m2 m2VarT3 = vVarCa != null ? vVarCa.T3(lVar) : null;
            LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
            rVar.l(new g0(lVar, lifecycleScope != null ? us4.i.d(lifecycleScope, null, new i0(m2VarT3, weakReference, rVar, null), 1, null) : null));
            obj = rVar.i();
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
