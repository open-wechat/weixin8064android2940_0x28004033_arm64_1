package i72;

import com.tencent.mm.plugin.finder.live.view.kc;
import zd2.d4;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f267902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d4 f267903e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(u1 u1Var, d4 d4Var) {
        super(0);
        this.f267902d = u1Var;
        this.f267903e = d4Var;
    }

    @Override // di5.a
    public Object invoke() {
        kc kcVar = this.f267902d.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(k0Var, ((zd2.v0) this.f267903e.business(zd2.v0.class)).f444185n, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
