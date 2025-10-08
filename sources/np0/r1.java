package np0;

import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.mm.R;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NarrationSegment f313201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(j2 j2Var, NarrationSegment narrationSegment, Continuation continuation) {
        super(2, continuation);
        this.f313200d = j2Var;
        this.f313201e = narrationSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f313200d, this.f313201e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r1 r1Var = (r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j2 j2Var = this.f313200d;
        ap0.a0 a0VarR4 = j2Var.r4();
        j2 j2Var2 = this.f313200d;
        d2 timbrePanelCallback = (d2) ((oh5.n) j2Var2.N).getValue();
        String strR = is4.a.r(j2Var2.getContext(), R.string.f48326mu4);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        ap0.j jVar = ap0.j.f8453d;
        NarrationSegment segment = this.f313201e;
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(timbrePanelCallback, "timbrePanelCallback");
        HashMap map = new HashMap();
        map.put("KEY_TIMBRE_ARGS", new ap0.h(segment, timbrePanelCallback, strR, jVar, false, true, false));
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(j2Var, a0VarR4, map, null, null, null, 28, null);
        return oh5.f0.f319900a;
    }
}
