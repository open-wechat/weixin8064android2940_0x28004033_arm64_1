package j1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h implements q2 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f275618d;

    /* renamed from: f, reason: collision with root package name */
    public Throwable f275620f;

    /* renamed from: e, reason: collision with root package name */
    public final Object f275619e = new Object();

    /* renamed from: g, reason: collision with root package name */
    public List f275621g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public List f275622h = new ArrayList();

    public h(di5.a aVar) {
        this.f275618d = aVar;
    }

    public final boolean d() {
        boolean z16;
        synchronized (this.f275619e) {
            z16 = !this.f275621g.isEmpty();
        }
        return z16;
    }

    public final void e(long j16) {
        Object objM311constructorimpl;
        synchronized (this.f275619e) {
            List list = this.f275621g;
            this.f275621g = this.f275622h;
            this.f275622h = list;
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                f fVar = (f) list.get(i16);
                fVar.getClass();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(fVar.f275598a.invoke(Long.valueOf(j16)));
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                fVar.f275599b.resumeWith(objM311constructorimpl);
            }
            list.clear();
        }
    }

    @Override // th5.l
    public Object fold(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // th5.l
    public th5.i get(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.a(this, key);
    }

    @Override // th5.i
    public th5.j getKey() {
        return p2.f275762d;
    }

    @Override // th5.l
    public th5.l minusKey(th5.j key) {
        kotlin.jvm.internal.o.g(key, "key");
        return th5.h.b(this, key);
    }

    @Override // th5.l
    public th5.l plus(th5.l context) {
        kotlin.jvm.internal.o.g(context, "context");
        return th5.g.a(this, context);
    }

    @Override // j1.q2
    public Object q(di5.l lVar, Continuation continuation) {
        di5.a aVar;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        synchronized (this.f275619e) {
            Throwable th6 = this.f275620f;
            if (th6 != null) {
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th6)));
            } else {
                h0Var.f292782d = new f(lVar, rVar);
                boolean z16 = !this.f275621g.isEmpty();
                List list = this.f275621g;
                Object obj = h0Var.f292782d;
                if (obj == null) {
                    kotlin.jvm.internal.o.o("awaiter");
                    throw null;
                }
                list.add((f) obj);
                boolean z17 = !z16;
                rVar.l(new g(this, h0Var));
                if (z17 && (aVar = this.f275618d) != null) {
                    try {
                        aVar.invoke();
                    } catch (Throwable th7) {
                        synchronized (this.f275619e) {
                            if (this.f275620f == null) {
                                this.f275620f = th7;
                                List list2 = this.f275621g;
                                int size = list2.size();
                                for (int i16 = 0; i16 < size; i16++) {
                                    Continuation continuation2 = ((f) list2.get(i16)).f275599b;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    continuation2.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(th7)));
                                }
                                this.f275621g.clear();
                            }
                        }
                    }
                }
            }
        }
        Object objI = rVar.i();
        uh5.a aVar2 = uh5.a.f373049d;
        return objI;
    }
}
