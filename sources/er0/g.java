package er0;

import bv4.n0;
import com.tencent.mm.modelgeo.Addr;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class g extends l implements p {

    /* renamed from: d */
    public Object f223257d;

    /* renamed from: e */
    public Object f223258e;

    /* renamed from: f */
    public int f223259f;

    /* renamed from: g */
    public /* synthetic */ Object f223260g;

    /* renamed from: h */
    public final /* synthetic */ k f223261h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f223261h = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f223261h, continuation);
        gVar.f223260g = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        k kVar;
        Throwable th6;
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223259f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar2 = this.f223261h;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.f223260g = kVar2;
                this.f223257d = this;
                this.f223258e = kVar2;
                this.f223259f = 1;
                r rVar = new r(uh5.f.b(this), 1);
                rVar.j();
                if (kVar2.f223271c) {
                    kVar2.f223273e = new e(rVar);
                    ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
                    ru0.p.d().j(kVar2.f223274f, true, false, false);
                    rVar.l(new f(kVar2));
                } else {
                    rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("No Location Permission"))));
                }
                Object objI = rVar.i();
                if (objI == aVar) {
                    return aVar;
                }
                kVar = kVar2;
                obj = objI;
            } catch (Throwable th7) {
                kVar = kVar2;
                th6 = th7;
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                kVar.f223272d = Result.m310boximpl(objM311constructorimpl);
                return f0.f319900a;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar = (k) this.f223258e;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th8) {
                th6 = th8;
                Result.Companion companion22 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                kVar.f223272d = Result.m310boximpl(objM311constructorimpl);
                return f0.f319900a;
            }
        }
        objM311constructorimpl = Result.m311constructorimpl((Addr) obj);
        kVar.f223272d = Result.m310boximpl(objM311constructorimpl);
        return f0.f319900a;
    }
}
