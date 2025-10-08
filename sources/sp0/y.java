package sp0;

import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f357865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FancyTextSegment f357866e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0 d0Var, FancyTextSegment fancyTextSegment, Continuation continuation) {
        super(2, continuation);
        this.f357865d = d0Var;
        this.f357866e = fancyTextSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f357865d, this.f357866e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((v0) ((oh5.n) this.f357865d.A).getValue()).u4(this.f357866e, kq0.b.f293544e, xo0.c.f425694e);
        return f0.f319900a;
    }
}
