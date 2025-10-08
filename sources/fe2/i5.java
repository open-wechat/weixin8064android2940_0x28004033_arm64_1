package fe2;

import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.plugin.finder.live.plugin.oh0;

/* loaded from: classes3.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(l5 l5Var) {
        super(0);
        this.f228116d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228116d;
        ni0.s sVarC = l5Var.C();
        if (sVarC != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            sVarC.M0(l5Var.f228155c1 ? 5 : 2);
        }
        oh0 oh0Var = l5Var.f228166h;
        if (oh0Var != null) {
            oh0Var.u1();
        }
        oh0 oh0Var2 = l5Var.f228166h;
        if (oh0Var2 == null) {
            return null;
        }
        TRTCVideoRatioLayout tRTCVideoRatioLayout = oh0Var2.f107731q.renderRatioLayout;
        tRTCVideoRatioLayout.getClass();
        tRTCVideoRatioLayout.f64578m.d(false);
        return oh5.f0.f319900a;
    }
}
