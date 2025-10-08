package rc2;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f344210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344211e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m82.h hVar, Continuation continuation, f0 f0Var) {
        super(2, continuation);
        this.f344210d = hVar;
        this.f344211e = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f344210d, continuation, this.f344211e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f344210d).f303333b;
        f0 f0Var = this.f344211e;
        com.tencent.mm.sdk.platformtools.m2.j(f0Var.H, "addNotice: getLivePrepare error: " + aVar2, null);
        u7.makeText(f0Var.f111497e, R.string.msg_net_error, 0).show();
        return oh5.f0.f319900a;
    }
}
