package rq0;

import com.tencent.maas.moviecomposing.ExportSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f348304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348304d = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f348304d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ExportSession exportSession = new ExportSession();
        this.f348304d.Y = exportSession;
        return exportSession;
    }
}
