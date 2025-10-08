package bk2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import xj2.p2;

/* loaded from: classes3.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f16784d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(u1 u1Var) {
        super(0);
        this.f16784d = u1Var;
    }

    @Override // di5.a
    public Object invoke() {
        n1 n1Var;
        p2 p2Var;
        u1 u1Var = this.f16784d;
        u1.f16793s.a(u1Var.U0().f422690d.f64551s, u1Var.X0());
        if (((dk2.j) u1Var.P0(dk2.j.class)).f212120f && (n1Var = (n1) u1Var.W0(n1.class)) != null) {
            boolean z16 = ((dk2.j) n1Var.P0(dk2.j.class)).C;
            String str = n1Var.f16747p;
            if (z16) {
                m2.s(str, "ReplayTransition1:transition playing!", null);
            } else {
                ((dk2.j) n1Var.P0(dk2.j.class)).C = true;
                ((dk2.j) n1Var.P0(dk2.j.class)).J3(1);
                m2.j(str, "ReplayTransition1:playTransition ready to play!", null);
                n1Var.R0().hideLoadingLayer(true);
                if (n1Var.f16754w == null) {
                    n1Var.f16754w = new e1(n1Var);
                    m2.j(str, "initTitleFadeTask!", null);
                }
                Runnable runnable = n1Var.f16754w;
                ViewGroup viewGroup = n1Var.f3734d;
                viewGroup.removeCallbacks(runnable);
                viewGroup.postDelayed(n1Var.f16754w, 2000L);
                LiveRoomControllerStore liveRoomControllerStoreF = xj2.k1.f424159r.a().f();
                if (liveRoomControllerStoreF != null && (p2Var = (p2) liveRoomControllerStoreF.controller(p2.class)) != null) {
                    m2.j(p2Var.f424214m, "startReplayTransition", null);
                    p2Var.N3();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
