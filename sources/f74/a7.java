package f74;

import android.content.Context;
import android.os.Bundle;
import gf5.kb0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class a7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226598d;

    /* renamed from: e, reason: collision with root package name */
    public int f226599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226600f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f226601g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f226602h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kb0 f226603i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x74.e f226604m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bundle f226605n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(u7 u7Var, Context context, boolean z16, kb0 kb0Var, x74.e eVar, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.f226600f = u7Var;
        this.f226601g = context;
        this.f226602h = z16;
        this.f226603i = kb0Var;
        this.f226604m = eVar;
        this.f226605n = bundle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a7(this.f226600f, this.f226601g, this.f226602h, this.f226603i, this.f226604m, this.f226605n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226599e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            u7 u7Var = this.f226600f;
            this.f226599e = 1;
            obj = u7.m(u7Var, false, false, this, 3, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        u7 u7Var2 = this.f226600f;
        Context context = this.f226601g;
        boolean z16 = this.f226602h;
        kb0 kb0Var = this.f226603i;
        x74.e eVar = this.f226604m;
        Bundle bundle = this.f226605n;
        this.f226598d = obj;
        this.f226599e = 2;
        if (u7Var2.H((bd0.p1) obj, context, z16, kb0Var, eVar, bundle, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
