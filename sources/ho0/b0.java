package ho0;

import com.tencent.maas.moviecomposing.segments.ClipSegment;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f263497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f263498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f263499f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(o0 o0Var, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f263498e = o0Var;
        this.f263499f = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f263498e, this.f263499f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException, NoSuchAlgorithmException, IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f263497d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f263497d = 1;
            obj = o0.a(this.f263498e, this.f263499f, this);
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
