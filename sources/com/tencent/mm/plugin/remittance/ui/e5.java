package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.e1 f148381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148382e;

    public e5(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.e1 e1Var) {
        this.f148382e = remittanceDetailUI;
        this.f148381d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$43", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.remittance.model.e1 e1Var = this.f148381d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "click customer info item: %s ,type:%s", e1Var.f147501a, Integer.valueOf(e1Var.f147502b.f147726a));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29405, 2, e1Var.f147501a);
        com.tencent.mm.plugin.remittance.model.v0 v0Var = e1Var.f147502b;
        int i16 = v0Var.f147726a;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "textInfo.jumpInfo.url \uff1a%s", v0Var.f147727b);
            com.tencent.mm.wallet_core.ui.r1.Y(this.f148382e.getContext(), e1Var.f147502b.f147727b, false);
        } else if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "unsupported jump type", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "textInfo.jumpInfo.username \uff1a%s", v0Var.f147728c);
            com.tencent.mm.plugin.remittance.model.v0 v0Var2 = e1Var.f147502b;
            com.tencent.mm.wallet_core.ui.r1.d0(v0Var2.f147728c, v0Var2.f147729d, 0, 1000);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$43", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
