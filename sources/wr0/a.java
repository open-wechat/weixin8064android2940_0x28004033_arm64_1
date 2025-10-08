package wr0;

import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f416715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f416716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f416716e = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f416716e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f416715d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = (n) this.f416716e.get();
            if (nVar != null) {
                this.f416715d = 1;
                Object objG = kotlinx.coroutines.l.g(((kotlinx.coroutines.internal.h) nVar.f416752e).f293145d, new i(nVar, null), this);
                if (objG != aVar) {
                    objG = f0Var;
                }
                if (objG == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
