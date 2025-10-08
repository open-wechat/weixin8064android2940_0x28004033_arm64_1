package bs0;

import com.tencent.mm.R;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f17714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f17715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ os0.l f17716f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var, os0.l lVar, Continuation continuation) {
        super(3, continuation);
        this.f17715e = d0Var;
        this.f17716f = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        z zVar = new z(this.f17715e, this.f17716f, (Continuation) obj3);
        zVar.f17714d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.n("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", (Throwable) this.f17714d, "maas error", new Object[0]);
        this.f17715e.C3().dismiss();
        ((MaasSdkUIC) this.f17716f).f4(R.string.m6j);
        return oh5.f0.f319900a;
    }
}
