package i72;

import com.tencent.mm.plugin.finder.live.view.kc;
import zd2.d4;

/* loaded from: classes3.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f267945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d4 f267946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(y2 y2Var, d4 d4Var) {
        super(0);
        this.f267945d = y2Var;
        this.f267946e = d4Var;
    }

    @Override // di5.a
    public Object invoke() {
        kc kcVar = this.f267945d.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            com.tencent.mm.plugin.finder.live.view.k0.fillBlurBg$default(k0Var, ((zd2.v0) this.f267946e.business(zd2.v0.class)).f444185n, false, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
