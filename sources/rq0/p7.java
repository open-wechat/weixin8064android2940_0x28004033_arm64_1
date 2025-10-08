package rq0;

import android.content.Context;
import io.clipworks.displaysys.DSRenderView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f348254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f348255f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(y8 y8Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f348254e = y8Var;
        this.f348255f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f348254e, this.f348255f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348253d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f348253d = 1;
            if (this.f348254e.V3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return new DSRenderView(this.f348255f);
    }
}
