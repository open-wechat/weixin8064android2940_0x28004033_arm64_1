package aa2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rg0.j1;
import x52.nl;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f2005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f2006e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(m82.h hVar, Continuation continuation, di5.a aVar) {
        super(2, continuation);
        this.f2005d = hVar;
        this.f2006e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f2005d, continuation, this.f2006e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        bVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLiveMicPayExchang", "checkSaveLicenseState success: 1", null);
        nl nlVar = nl.f420402a;
        m2.j("Finder.FinderLiveConfig", "set LIVE_PAY_MIC_VISITOR_LICENSE value:1", null);
        j1.u().d().x(y2.USERINFO_LIVE_KNOW_LICENSE_PAY_VISITOR_MIC_INT_SYNC, 1);
        this.f2006e.invoke();
        return oh5.f0.f319900a;
    }
}
