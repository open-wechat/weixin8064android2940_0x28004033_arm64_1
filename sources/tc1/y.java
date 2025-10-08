package tc1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f363583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(k0 k0Var, t0 t0Var) {
        super(0);
        this.f363582d = k0Var;
        this.f363583e = t0Var;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0VarO = this.f363582d.f363519d.O();
        s0VarO.getClass();
        t0 usageInfoItem = this.f363583e;
        kotlin.jvm.internal.o.g(usageInfoItem, "usageInfoItem");
        m2.j("MicroMsg.AppBrand.UserInfoRevokeViewModel", "onRevokeBtnClick", null);
        kotlinx.coroutines.l.d(androidx.lifecycle.z.a(s0VarO.f363554d), null, null, new r0(s0VarO, usageInfoItem, null), 3, null);
        return oh5.f0.f319900a;
    }
}
