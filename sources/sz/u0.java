package sz;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class u0 extends com.tencent.mm.sdk.event.n {
    public u0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.SystemUpgradeIListener", "system upgrade start to get expt app", null);
        oy1.e.Hb().ic(false);
        oy1.e.Hb().Mc(3);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(863L, 175L, 1L);
        return false;
    }
}
