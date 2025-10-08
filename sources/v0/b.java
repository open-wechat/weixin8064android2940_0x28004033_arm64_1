package v0;

import j1.p4;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public Object f377368d;

    /* renamed from: e, reason: collision with root package name */
    public Object f377369e;

    /* renamed from: f, reason: collision with root package name */
    public int f377370f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f377371g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f377372h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f377373i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f377374m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f377375n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Object obj, k kVar, long j16, di5.l lVar, Continuation continuation) {
        super(1, continuation);
        this.f377371g = dVar;
        this.f377372h = obj;
        this.f377373i = kVar;
        this.f377374m = j16;
        this.f377375n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new b(this.f377371g, this.f377372h, this.f377373i, this.f377374m, this.f377375n, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((b) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.c0 c0Var;
        q qVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f377370f;
        d dVar = this.f377371g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                q qVar2 = dVar.f377403c;
                v vVar = (v) ((w2) dVar.f377401a).f377644a.invoke(this.f377372h);
                qVar2.getClass();
                kotlin.jvm.internal.o.g(vVar, "<set-?>");
                qVar2.f377583f = vVar;
                ((p4) dVar.f377405e).setValue(this.f377373i.f());
                ((p4) dVar.f377404d).setValue(Boolean.TRUE);
                q qVar3 = dVar.f377403c;
                q qVar4 = new q(qVar3.f377581d, qVar3.getValue(), w.a(qVar3.f377583f), qVar3.f377584g, Long.MIN_VALUE, qVar3.f377586i);
                kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
                k kVar = this.f377373i;
                long j16 = this.f377374m;
                a aVar2 = new a(dVar, qVar4, this.f377375n, c0Var2);
                this.f377368d = qVar4;
                this.f377369e = c0Var2;
                this.f377370f = 1;
                if (y1.a(qVar4, kVar, j16, aVar2, this) == aVar) {
                    return aVar;
                }
                c0Var = c0Var2;
                qVar = qVar4;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0Var = (kotlin.jvm.internal.c0) this.f377369e;
                qVar = (q) this.f377368d;
                ResultKt.throwOnFailure(obj);
            }
            l lVar = c0Var.f292771d ? l.BoundReached : l.Finished;
            q qVar5 = dVar.f377403c;
            qVar5.f377583f.d();
            qVar5.f377584g = Long.MIN_VALUE;
            ((p4) dVar.f377404d).setValue(Boolean.FALSE);
            return new m(qVar, lVar);
        } catch (CancellationException e16) {
            q qVar6 = dVar.f377403c;
            qVar6.f377583f.d();
            qVar6.f377584g = Long.MIN_VALUE;
            ((p4) dVar.f377404d).setValue(Boolean.FALSE);
            throw e16;
        }
    }
}
