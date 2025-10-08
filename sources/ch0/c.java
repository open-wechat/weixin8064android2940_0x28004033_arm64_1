package ch0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes2.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f23774d;

    /* renamed from: e, reason: collision with root package name */
    public Object f23775e;

    /* renamed from: f, reason: collision with root package name */
    public int f23776f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f23777g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f65.d f23778h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.tencent.mm.modelbase.i iVar, f65.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f23777g = iVar;
        this.f23778h = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f23777g, this.f23778h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23776f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.modelbase.i iVar = this.f23777g;
            this.f23774d = iVar;
            f65.d dVar = this.f23778h;
            this.f23775e = dVar;
            this.f23776f = 1;
            r rVar = new r(uh5.f.b(this), 1);
            rVar.j();
            rVar.l(new a(iVar.j().L(dVar, new b(rVar))));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
