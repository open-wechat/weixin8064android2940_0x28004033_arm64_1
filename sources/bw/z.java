package bw;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f18555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f18556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f18557f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f18558g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(h1 h1Var, d0 d0Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f18556e = h1Var;
        this.f18557f = d0Var;
        this.f18558g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f18556e, this.f18557f, this.f18558g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f18555d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = this.f18556e.ordinal();
            Context context = this.f18558g;
            d0 d0Var = this.f18557f;
            if (iOrdinal == 2) {
                this.f18555d = 1;
                if (d0.ga(d0Var, context, R.string.n5q, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal == 3) {
                this.f18555d = 2;
                if (d0.ga(d0Var, context, R.string.n5p, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1 && i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
