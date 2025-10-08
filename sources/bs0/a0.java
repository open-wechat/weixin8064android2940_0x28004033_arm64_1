package bs0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f17583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f17584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f17585f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(kotlin.jvm.internal.c0 c0Var, d0 d0Var, Continuation continuation) {
        super(3, continuation);
        this.f17584e = c0Var;
        this.f17585f = d0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        a0 a0Var = new a0(this.f17584e, this.f17585f, (Continuation) obj3);
        a0Var.f17583d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        a0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f17583d;
        m2.j("MaasMultiTemplate.MaasAlbumMultiTemplateOverlayUIC", "change on completion", null);
        this.f17584e.f292771d = th6 == null;
        this.f17585f.C3().dismiss();
        return oh5.f0.f319900a;
    }
}
