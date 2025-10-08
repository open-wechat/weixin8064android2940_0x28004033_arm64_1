package uz0;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.hc4;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f376994d;

    /* renamed from: e, reason: collision with root package name */
    public int f376995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f376996f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f376997g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hc4 f376998h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.l lVar, Context context, hc4 hc4Var, Continuation continuation) {
        super(2, continuation);
        this.f376996f = lVar;
        this.f376997g = context;
        this.f376998h = hc4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f376996f, this.f376997g, this.f376998h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        di5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376995e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            n nVar = n.f376999a;
            di5.l lVar2 = this.f376996f;
            this.f376994d = lVar2;
            this.f376995e = 1;
            obj = nVar.b(this.f376997g, this.f376998h, "BeforeReg", this);
            if (obj == aVar) {
                return aVar;
            }
            lVar = lVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (di5.l) this.f376994d;
            ResultKt.throwOnFailure(obj);
        }
        lVar.invoke(obj);
        return f0.f319900a;
    }
}
