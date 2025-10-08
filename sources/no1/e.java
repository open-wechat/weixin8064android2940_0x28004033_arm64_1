package no1;

import android.graphics.SurfaceTexture;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import yo1.j;

/* loaded from: classes13.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ ro1.h f312993d;

    /* renamed from: e */
    public final /* synthetic */ String f312994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ro1.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f312993d = hVar;
        this.f312994e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f312993d, this.f312994e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j jVar = this.f312993d.f347627g;
        jVar.getClass();
        String username = this.f312994e;
        o.g(username, "username");
        yo1.c cVar = jVar.f438162h;
        if (cVar == null) {
            lm0.c cVarB = lm0.b.b(false, 19L);
            jVar.f438160f.add(cVarB);
            yo1.c cVar2 = new yo1.c(jVar, username, cVarB);
            jVar.f438162h = cVar2;
            cVar = cVar2;
        }
        lm0.c cVar3 = cVar.f438128b;
        return new oh5.l(cVar3, new SurfaceTexture(cVar3.f298746e));
    }
}
