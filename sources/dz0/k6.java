package dz0;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vi2;

/* loaded from: classes3.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f217246d;

    /* renamed from: e */
    public final /* synthetic */ w6 f217247e;

    /* renamed from: f */
    public final /* synthetic */ Context f217248f;

    /* renamed from: g */
    public final /* synthetic */ vi2 f217249g;

    /* renamed from: h */
    public final /* synthetic */ String f217250h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(w6 w6Var, Context context, vi2 vi2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f217247e = w6Var;
        this.f217248f = context;
        this.f217249g = vi2Var;
        this.f217250h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k6(this.f217247e, this.f217248f, this.f217249g, this.f217250h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f217246d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w6 w6Var = this.f217247e;
            Context context = this.f217248f;
            vi2 vi2Var = this.f217249g;
            String str = this.f217250h;
            this.f217246d = 1;
            if (pp2.f5.Dd(w6Var, context, vi2Var, null, str, false, false, this, 48, null) == aVar) {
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
