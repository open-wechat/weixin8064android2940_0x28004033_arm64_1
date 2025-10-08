package hp1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import wq4.od4;

/* loaded from: classes10.dex */
public class r implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ CollectBillUI f264062a;

    public r(CollectBillUI collectBillUI) {
        this.f264062a = collectBillUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectBillUI", "update switch: %B", Boolean.valueOf(z16));
        CollectBillUI collectBillUI = this.f264062a;
        collectBillUI.f90947n.setCheck(z16);
        collectBillUI.f90949p.setCheck(z16);
        if (z16) {
            collectBillUI.B |= 32768;
            collectBillUI.f90946m.setImageResource(R.raw.collect_sound_on);
            collectBillUI.f90948o.setImageResource(R.raw.collect_sound_on);
            co.a.makeText(collectBillUI.getContext(), R.string.b_d, 1).show();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 11);
            i16 = 1;
        } else {
            collectBillUI.B &= -32769;
            collectBillUI.f90946m.setImageResource(R.raw.collect_sound_off);
            collectBillUI.f90948o.setImageResource(R.raw.collect_sound_off);
            co.a.makeText(collectBillUI.getContext(), R.string.b_2, 1).show();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 12);
            i16 = 2;
        }
        rg0.j1.i();
        rg0.j1.u().d().w(147457, Long.valueOf(collectBillUI.B));
        od4 od4Var = new od4();
        od4Var.f406493d = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(209, od4Var));
        if (i16 == 1) {
            bp1.f.ga().da();
        } else {
            bp1.f.ga().aa();
        }
    }
}
