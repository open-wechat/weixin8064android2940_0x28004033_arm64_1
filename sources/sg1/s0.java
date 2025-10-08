package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f355938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355939e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(x0 x0Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f355938d = x0Var;
        this.f355939e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f355938d, this.f355939e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int iB = pg.a.b("clicfg_win_version_num", 1661404671);
        int iB2 = pg.a.b("clicfg_mac_version_num", 319095048);
        int iB3 = pg.a.b("clicfg_linux_version_num", Integer.MAX_VALUE);
        int iB4 = pg.a.b("clicfg_xwechat_ohos_version_num", Integer.MAX_VALUE);
        x0 x0Var = this.f355938d;
        m2.j(x0Var.f355972a, "[getPcMinVersionAsync] win=" + iB + ", mac=" + iB2 + ", linux=" + iB3 + ", ohosPc=" + iB4, null);
        com.tencent.wechat.aff.migration.g gVar = x0Var.f355973b;
        if (gVar != null) {
            gVar.W(this.f355939e, iB, iB2, iB3, iB4);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("callback");
        throw null;
    }
}
