package g63;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import rg0.j1;

/* loaded from: classes8.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f236221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f236222e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f236223f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f236222e = qVar;
        this.f236223f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f236222e, this.f236223f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f236221d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
            if (lifecycleScope == null) {
                return null;
            }
            q2 q2VarD = kotlinx.coroutines.l.d(lifecycleScope, null, null, new m(this.f236222e, this.f236223f, null), 3, null);
            this.f236221d = 1;
            if (((b3) q2VarD).S(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
