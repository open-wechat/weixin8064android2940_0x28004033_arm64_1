package lp0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import lo0.h;
import lo0.i;
import oh5.f0;
import rq0.n5;
import vh5.l;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f299022d;

    /* renamed from: e */
    public final /* synthetic */ gp0.a f299023e;

    /* renamed from: f */
    public final /* synthetic */ f f299024f;

    /* renamed from: g */
    public final /* synthetic */ gp0.b f299025g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(gp0.a aVar, f fVar, gp0.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f299023e = aVar;
        this.f299024f = fVar;
        this.f299025g = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f299023e, this.f299024f, this.f299025g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299022d;
        gp0.b bVar = this.f299025g;
        gp0.a clipData = this.f299023e;
        f fVar = this.f299024f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar = clipData.f255098b;
            if (iVar != i.f298885d) {
                if (iVar == i.f298887f) {
                    fVar.getClass();
                    bVar.getClass();
                    h hVarB = fVar.b(bVar);
                    o.g(clipData, "clipData");
                    h hVar = new h(gp0.c.a((gp0.c) hVarB.f298884a, null, null, new gp0.h(clipData), 3, null));
                    fVar.getClass();
                    fVar.f299028c.setValue(hVar);
                }
                return f0.f319900a;
            }
            fVar.getClass();
            bVar.getClass();
            h hVarD = qo0.e.d(fVar.b(bVar), gp0.a.a(clipData, null, i.f298886e, 1, null));
            fVar.getClass();
            fVar.f299028c.setValue(hVarD);
            n5 n5Var = fVar.f299026a;
            String str = clipData.f255097a.f29674b;
            o.f(str, "getMaterialID(...)");
            this.f299022d = 1;
            if (n5Var.S3(str, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        fVar.getClass();
        bVar.getClass();
        h hVarD2 = qo0.e.d(fVar.b(bVar), gp0.a.a(clipData, null, i.f298887f, 1, null));
        fVar.getClass();
        fVar.f299028c.setValue(hVarD2);
        return f0.f319900a;
    }
}
