package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f267722e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(m82.h hVar, Continuation continuation, m3 m3Var) {
        super(2, continuation);
        this.f267721d = hVar;
        this.f267722e = m3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f267721d, continuation, this.f267722e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e3 e3Var = (e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f267721d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePayMicControl", "applyPayMicRequest fail : " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        m3 m3Var = this.f267722e;
        if (jVar != null && (str = jVar.f23799g) != null) {
            if (str.length() > 0) {
                u7.makeText(m3Var.B3(), str, 0).show();
            }
        }
        m3Var.P3();
        return oh5.f0.f319900a;
    }
}
