package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f355961d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f355962e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f355961d = x0Var;
        this.f355962e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f355961d, this.f355962e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v0 v0Var = (v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = this.f355961d;
        m2.j(x0Var.f355972a, "notify network changed. reason=" + this.f355962e, null);
        com.tencent.wechat.aff.migration.g gVar = x0Var.f355973b;
        if (gVar != null) {
            gVar.k();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }
}
