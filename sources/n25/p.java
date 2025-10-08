package n25;

import android.content.Context;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ox.o1;

/* loaded from: classes.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f308501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ux4.f f308503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f308504g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, ux4.f fVar, i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f308502e = context;
        this.f308503f = fVar;
        this.f308504g = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f308502e, this.f308503f, this.f308504g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308501d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o1 o1Var = (o1) bv4.n0.c(o1.class);
            Context context = this.f308502e;
            kotlin.jvm.internal.o.f(context, "$context");
            ux4.f fVar = this.f308503f;
            String string = fVar.getString(fVar.f25376d + 1);
            this.f308501d = 1;
            if (((nx.l) o1Var).Ma(context, string, this.f308504g, this) == aVar) {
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
