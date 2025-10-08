package x72;

import ah0.v;
import android.content.Context;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.platformtools.m2;
import qb2.cd;
import qb2.nc;
import wq4.ca1;
import wq4.kp0;
import wq4.mu2;
import wq4.v61;
import wq4.vj1;
import zd2.c6;

/* loaded from: classes3.dex */
public final class i extends d72.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        mu2 mu2Var;
        ca1 ca1Var;
        mu2 mu2Var2;
        vj1 vj1Var;
        h hVar;
        kp0 kp0Var = null;
        if (v61Var != null && (mu2Var2 = (mu2) v61Var.getCustom(66)) != null && (vj1Var = (vj1) mu2Var2.getCustom(0)) != null) {
            cd cdVar = new cd(vj1Var);
            ((c6) business(c6.class)).L3(cdVar);
            StringBuilder sb6 = new StringBuilder("join live set flash sale info, cancel = ");
            int i16 = cdVar.f334245c;
            sb6.append(i16);
            m2.j("FlashSaleDataController", sb6.toString(), null);
            if (i16 != 0) {
                h hVar2 = (h) controller(h.class);
                if (hVar2 != null) {
                    v.V(new b(hVar2));
                }
            } else {
                k0 k0Var = nc.f334687d;
                if (k0Var != null && (hVar = (h) k0Var.getController(h.class)) != null) {
                    hVar.N3();
                }
                Context contextB3 = B3();
                kc kcVar = this.f208501e;
                s.b(cdVar, contextB3, kcVar instanceof k0 ? (k0) kcVar : null);
            }
        }
        if (v61Var == null || (mu2Var = (mu2) v61Var.getCustom(66)) == null || (ca1Var = (ca1) mu2Var.getCustom(1)) == null) {
            return;
        }
        m2.j("FlashSaleDataController", "join live set flash sale config", null);
        kp0 kp0Var2 = new kp0();
        com.tencent.mm.protobuf.g byteString = ca1Var.getByteString(0);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG != null) {
            try {
                kp0Var2.parseFrom(bArrG);
                kp0Var = kp0Var2;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        ((c6) business(c6.class)).K3(kp0Var);
    }
}
