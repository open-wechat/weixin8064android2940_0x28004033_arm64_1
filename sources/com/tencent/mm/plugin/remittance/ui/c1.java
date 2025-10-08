package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.sb;

/* loaded from: classes10.dex */
public class c1 extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceBaseUI f148335e;

    public c1(RemittanceBaseUI remittanceBaseUI) {
        this.f148335e = remittanceBaseUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        RemittanceBaseUI remittanceBaseUI = this.f148335e;
        if (remittanceBaseUI.f147821o == 33) {
            remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, remittanceBaseUI.N, "", null);
        } else {
            remittanceBaseUI.f147814f = com.tencent.mm.sdk.platformtools.x8.F(remittanceBaseUI.f147829s.getText(), 0.0d);
            if (!remittanceBaseUI.f147829s.n()) {
                tw4.u7.makeText(remittanceBaseUI.getContext(), R.string.kfm, 0).show();
            } else if (remittanceBaseUI.f147814f < 0.01d) {
                remittanceBaseUI.W6();
            } else {
                remittanceBaseUI.hideTenpayKB();
                remittanceBaseUI.Q6(remittanceBaseUI.I, remittanceBaseUI.f147822p, remittanceBaseUI.f147812J, remittanceBaseUI.K, remittanceBaseUI.L, null, "", null);
            }
        }
        remittanceBaseUI.getClass();
        if (remittanceBaseUI.f147820n == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 15, 1);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 6, 1);
        }
        if (remittanceBaseUI.f147820n != 1 || com.tencent.mm.sdk.platformtools.x8.K0(remittanceBaseUI.I)) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14074, 2);
    }
}
