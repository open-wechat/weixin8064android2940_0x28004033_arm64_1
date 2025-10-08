package y62;

import android.content.Context;
import com.tencent.mm.live.core.view.LiveVideoView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class il implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ kl f430917d;

    public il(kl klVar) {
        this.f430917d = klVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ni0.s sVar;
        vh0.p pVar;
        xd2.u uVar = (xd2.u) obj;
        ei0.v0 v0Var = qb2.nc.f334685c;
        boolean z16 = (v0Var == null || (pVar = v0Var.D) == null || !pVar.f()) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("LiveMiniWindowController", "liveInfoChangeLiveData collect value " + uVar + " isFloatMode: " + z16, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            boolean z17 = uVar instanceof xd2.h;
            kl klVar = this.f430917d;
            if (z17) {
                klVar.getClass();
                String str = ((xd2.h) uVar).f422664a.f423951d;
                if (com.tencent.mm.sdk.platformtools.x8.D0(((zd2.v0) klVar.business(zd2.v0.class)).k5(), str != null ? str : "")) {
                    ei0.v0 v0Var2 = qb2.nc.f334685c;
                    sVar = v0Var2 instanceof ni0.s ? (ni0.s) v0Var2 : null;
                    if (sVar != null) {
                        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        LiveVideoView liveVideoView = new LiveVideoView(context);
                        qi0.n nVar = sVar.f221494p;
                        if (nVar != null) {
                            nVar.e(liveVideoView);
                        }
                        if (sVar.G1.f356126a == null) {
                            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                            kotlin.jvm.internal.o.f(context2, "getContext(...)");
                            sVar.T0(context2, md2.k4.f304092a.g0("LiveMiniWindowController"), new gl(), ((zd2.v0) klVar.business(zd2.v0.class)).e5());
                        }
                        sVar.N0(1, liveVideoView, hl.f430833d);
                    }
                }
            } else if (uVar instanceof xd2.a) {
                klVar.getClass();
                String str2 = ((xd2.a) uVar).f422607a.f423935c;
                if (com.tencent.mm.sdk.platformtools.x8.D0(((zd2.v0) klVar.business(zd2.v0.class)).k5(), str2 != null ? str2 : "")) {
                    ei0.v0 v0Var3 = qb2.nc.f334685c;
                    sVar = v0Var3 instanceof ni0.s ? (ni0.s) v0Var3 : null;
                    if (sVar != null) {
                        sVar.O0(true);
                    }
                }
            }
        }
        return f0Var;
    }
}
