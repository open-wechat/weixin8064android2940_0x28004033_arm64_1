package gf3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f238029d;

    /* renamed from: e, reason: collision with root package name */
    public Object f238030e;

    /* renamed from: f, reason: collision with root package name */
    public Object f238031f;

    /* renamed from: g, reason: collision with root package name */
    public int f238032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f238033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f238034i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f238033h = qVar;
        this.f238034i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f238033h, this.f238034i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        q qVar;
        Object obj2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f238032g;
        q qVar2 = this.f238033h;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.sync.d dVar = qVar2.f238053b;
                this.f238029d = dVar;
                this.f238030e = qVar2;
                str = this.f238034i;
                this.f238031f = str;
                this.f238032g = 1;
                kotlinx.coroutines.sync.k kVar = (kotlinx.coroutines.sync.k) dVar;
                if (kVar.b(null, this) == aVar) {
                    return aVar;
                }
                qVar = qVar2;
                obj2 = kVar;
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return f0.f319900a;
                }
                str = (String) this.f238031f;
                qVar = (q) this.f238030e;
                Object obj3 = (kotlinx.coroutines.sync.d) this.f238029d;
                ResultKt.throwOnFailure(obj);
                obj2 = obj3;
            }
            hf3.i iVar = qVar.f238054c;
            if (iVar != null && kotlin.jvm.internal.o.b(iVar.f261272e.J0(), str)) {
                qVar.f238054c = null;
            }
            for (hf3.i iVar2 : qVar.c()) {
                if (kotlin.jvm.internal.o.b(iVar2.f261272e.J0(), str)) {
                    qVar.c().remove(iVar2);
                }
            }
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            this.f238029d = null;
            this.f238030e = null;
            this.f238031f = null;
            this.f238032g = 2;
            if (qVar2.e(this) == aVar) {
                return aVar;
            }
            return f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.k) obj2).d(null);
            throw th6;
        }
    }
}
