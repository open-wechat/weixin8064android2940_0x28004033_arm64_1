package hp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import cp0.i1;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import pq0.a0;
import pq0.r;
import rq0.y8;

/* loaded from: classes6.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f263828d;

    /* renamed from: e, reason: collision with root package name */
    public Object f263829e;

    /* renamed from: f, reason: collision with root package name */
    public int f263830f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f263831g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJID f263832h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i1 f263833i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a0 a0Var, MJID mjid, i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f263831g = a0Var;
        this.f263832h = mjid;
        this.f263833i = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f263831g, this.f263832h, this.f263833i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        i1 i1Var;
        r rVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f263830f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator it = this.f263831g.f329777g.f329857e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((r) next).f329848b, this.f263832h)) {
                    break;
                }
            }
            r rVar2 = (r) next;
            if (rVar2 != null) {
                i1Var = this.f263833i;
                y8 y8VarG3 = i1Var.G3();
                kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
                MJTime mJTimeH = rVar2.h();
                this.f263828d = i1Var;
                this.f263829e = rVar2;
                this.f263830f = 1;
                if (y8.T3(y8VarG3, null, mJTimeH, false, this, 5, null) == aVar) {
                    return aVar;
                }
                rVar = rVar2;
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rVar = (r) this.f263829e;
        i1Var = (i1) this.f263828d;
        ResultKt.throwOnFailure(obj);
        i1Var.n4(rVar.h());
        return f0.f319900a;
    }
}
