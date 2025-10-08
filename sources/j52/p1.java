package j52;

import android.content.Context;
import android.widget.TextView;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f277160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f277161f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(TextView textView, v1 v1Var, Continuation continuation) {
        super(2, continuation);
        this.f277160e = textView;
        this.f277161f = v1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f277160e, this.f277161f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277159d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            Context context = this.f277160e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f277159d = 1;
            obj = ((w6) f5Var).lh(context, 0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) ((oh5.l) obj).f319907d).booleanValue()) {
            v1.D3(this.f277161f);
        }
        return oh5.f0.f319900a;
    }
}
