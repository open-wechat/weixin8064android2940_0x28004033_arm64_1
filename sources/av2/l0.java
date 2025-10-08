package av2;

import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import nt0.ac;
import rd5.t0;

/* loaded from: classes9.dex */
public class l0 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        ((t0) t0.f344539d).h(new k0(this, p0Var), "GameSysCmdMsgListener");
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
        if (r0Var == null || x8.K0(r0Var.f66661d) || x8.K0(r0Var.f66662e)) {
            return;
        }
        m2.j("GameSysCmdMsgListener", "delete msgType:%s, msgId:%s", r0Var.f66661d, r0Var.f66662e);
        if ("gamecenter".equalsIgnoreCase(r0Var.f66661d)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(r0Var.f66662e);
            com.tencent.mm.plugin.game.model.r.a(arrayList, false);
        }
    }
}
