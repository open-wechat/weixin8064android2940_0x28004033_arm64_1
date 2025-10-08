package vh2;

import android.app.Activity;
import com.tencent.mm.ui.MMActivity;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes9.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f381761d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f381762e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f381763f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f381764g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f381765h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f381766i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, int i16, int i17, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f381763f = hVar;
        this.f381764g = i16;
        this.f381765h = i17;
        this.f381766i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f381763f, this.f381764g, this.f381765h, this.f381766i, continuation);
        cVar.f381762e = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f381761d;
        boolean z16 = this.f381766i;
        h hVar = this.f381763f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f381762e;
            b bVar = new b(this.f381764g, this.f381765h, z16, hVar);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            q2 q2Var = (q2) f7257e.get(p2.f293217d);
            Activity activity = hVar.f381776a;
            o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            zg2.g gVar = new zg2.g(bVar, q2Var, (MMActivity) activity, hVar.f381782g);
            this.f381761d = 1;
            obj = iq1.l.j(gVar, false, this, 1, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        th5.l lVar = ((kotlinx.coroutines.internal.h) hVar.f381777b).f293145d;
        a aVar2 = new a((com.tencent.mm.modelbase.f) obj, hVar, z16, null);
        this.f381761d = 2;
        if (kotlinx.coroutines.l.g(lVar, aVar2, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
