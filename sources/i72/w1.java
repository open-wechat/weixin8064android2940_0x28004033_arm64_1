package i72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.qs1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class w1 extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final void N3(xd2.p pVar, qs1 qs1Var) {
        th1 th1Var = pVar.f422736r;
        if (th1Var != null) {
            th1 th1Var2 = (th1) qs1Var.getCustom(0);
            th1Var.set(15, Long.valueOf(th1Var2 != null ? th1Var2.getLong(15) : 0L));
        }
        if (!kotlin.jvm.internal.o.b(qs1Var.getString(2), pVar.A)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicCoverController", "livemsg: user " + pVar.f422722d + " id " + pVar.f422719a + " board key change from " + pVar.A + " to " + qs1Var.getString(2), null);
        }
        pVar.A = qs1Var.getString(2);
        pVar.B = qs1Var.getInteger(3);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    /* JADX WARN: Removed duplicated region for block: B:352:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x028a  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveMsg(wq4.g21 r17) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.w1.onLiveMsg(wq4.g21):void");
    }
}
