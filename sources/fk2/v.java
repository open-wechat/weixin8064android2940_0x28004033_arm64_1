package fk2;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.FinderIsDaWangStruct;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f230664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, Continuation continuation) {
        super(2, continuation);
        this.f230664d = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f230664d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar = (v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int iFa = ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).fa();
        long j16 = iFa == 3 ? 1L : 0L;
        long jD = com.tencent.mm.sdk.platformtools.w4.r(this.f230664d) ? 5L : com.tencent.mm.sdk.platformtools.w4.d(r2);
        FinderIsDaWangStruct finderIsDaWangStruct = new FinderIsDaWangStruct();
        finderIsDaWangStruct.f54136d = j16;
        finderIsDaWangStruct.f54137e = jD;
        finderIsDaWangStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("FinderDaWangReporter", "[report24022] simType:" + iFa + ", info:" + finderIsDaWangStruct.n(), null);
        return oh5.f0.f319900a;
    }
}
