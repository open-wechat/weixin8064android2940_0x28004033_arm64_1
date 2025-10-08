package bd0;

import android.content.Context;
import io.flutter.embedding.engine.dart.DartExecutor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f14209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f14210f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DartExecutor.DartEntrypoint f14211g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f14212h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f14213i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f14214m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(q qVar, Context context, DartExecutor.DartEntrypoint dartEntrypoint, String str, boolean z16, List list, Continuation continuation) {
        super(2, continuation);
        this.f14209e = qVar;
        this.f14210f = context;
        this.f14211g = dartEntrypoint;
        this.f14212h = str;
        this.f14213i = z16;
        this.f14214m = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f14209e, this.f14210f, this.f14211g, this.f14212h, this.f14213i, this.f14214m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14208d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q qVar = this.f14209e;
            Context context = this.f14210f;
            DartExecutor.DartEntrypoint dartEntrypoint = this.f14211g;
            String str = this.f14212h;
            boolean z16 = this.f14213i;
            List list = this.f14214m;
            this.f14208d = 1;
            obj = qVar.c(context, dartEntrypoint, str, z16, list, this);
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
