package fe2;

import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.oh0;
import com.tencent.rtmp.TXLivePlayConfig;

/* loaded from: classes3.dex */
public final class v3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(l5 l5Var) {
        super(0);
        this.f228358d = l5Var;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        l5 l5Var = this.f228358d;
        if (((zd2.v0) l5Var.c(zd2.v0.class)).C3() == 1 && !((zd2.x0) l5Var.c(zd2.x0.class)).N3()) {
            oh0 oh0Var = l5Var.f228166h;
            if (oh0Var != null) {
                oh0Var.s1();
            }
            oh0 oh0Var2 = l5Var.f228166h;
            if (oh0Var2 != null) {
                oh0Var2.K0(8);
            }
            h90 h90Var = l5Var.f228163g;
            if (h90Var != null) {
                h90Var.K0(0);
            }
            h90 h90Var2 = l5Var.f228163g;
            if (h90Var2 != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                TXLivePlayConfig tXLivePlayConfigG0 = k4Var.g0(l5Var.f228160f);
                tb2.e eVar = l5Var.f389186a;
                td2.c cVar = l5Var.f389183c;
                h90.D1(h90Var2, 0, tXLivePlayConfigG0, k4Var.U0(eVar, cVar != null ? cVar.isLandscape() : false, false), false, false, null, null, 105, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
