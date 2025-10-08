package xl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ s f424630d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s sVar, Continuation continuation) {
        super(2, continuation);
        this.f424630d = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f424630d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s sVar = this.f424630d;
        if (sVar.f424650z.a(false)) {
            m2.j("MicroMsg.Camera.Camera2Impl", "onZoomInt to send Req", null);
            sVar.O();
        }
        return f0.f319900a;
    }
}
