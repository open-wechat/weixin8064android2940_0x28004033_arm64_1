package n22;

import android.content.Context;
import com.tencent.pigeon.mm_foundation.MMLocationGeoMode;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f308332d;

    /* renamed from: e, reason: collision with root package name */
    public int f308333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f308334f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context, Continuation continuation) {
        super(2, continuation);
        this.f308334f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f308334f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308333e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.f308334f;
            this.f308332d = context;
            this.f308333e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ((q40.g0) ((r40.c0) bv4.n0.c(r40.c0.class))).da(context, 0L, MMLocationGeoMode.GCJ02, new y(rVar));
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
