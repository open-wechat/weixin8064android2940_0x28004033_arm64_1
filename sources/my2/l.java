package my2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f307741d;

    /* renamed from: e */
    public Object f307742e;

    /* renamed from: f */
    public int f307743f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.modelbase.i f307744g;

    /* renamed from: h */
    public final /* synthetic */ f65.d f307745h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(com.tencent.mm.modelbase.i iVar, f65.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f307744g = iVar;
        this.f307745h = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f307744g, this.f307745h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f307743f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.modelbase.i iVar = this.f307744g;
            this.f307741d = iVar;
            f65.d dVar = this.f307745h;
            this.f307742e = dVar;
            this.f307743f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            iVar.j().L(dVar, new k(rVar));
            rVar.l(new j(iVar));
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
