package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ib extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vb f299704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f299705f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(vb vbVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f299704e = vbVar;
        this.f299705f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ib(this.f299704e, this.f299705f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ib) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299703d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.l lVar = this.f299705f;
            vb vbVar = this.f299704e;
            hb hbVar = new hb(vbVar, lVar);
            this.f299703d = 1;
            if (vbVar.O0("1008", hbVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
