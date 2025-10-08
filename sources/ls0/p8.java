package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class p8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamSession f299919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q9 f299920f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(MJCamSession mJCamSession, q9 q9Var, Continuation continuation) {
        super(2, continuation);
        this.f299919e = mJCamSession;
        this.f299920f = q9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p8(this.f299919e, this.f299920f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299918d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o8 o8Var = new o8(this.f299919e, this.f299920f);
            this.f299918d = 1;
            if (j.b("1023", o8Var, this) == aVar) {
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
