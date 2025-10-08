package com.tencent.mm.plugin.remittance.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f148406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.b1 f148407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148408f;

    public f5(RemittanceDetailUI remittanceDetailUI, String str, com.tencent.mm.plugin.remittance.model.b1 b1Var) {
        this.f148408f = remittanceDetailUI;
        this.f148406d = str;
        this.f148407e = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$44", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29405, 2, this.f148406d);
        com.tencent.mm.plugin.remittance.model.b1 b1Var = this.f148407e;
        com.tencent.mm.plugin.remittance.model.v0 v0Var = b1Var.f147486f;
        int i16 = v0Var.f147726a;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "textInfo.jumpInfo.url \uff1a%s", v0Var.f147727b);
            com.tencent.mm.wallet_core.ui.r1.Y(this.f148408f.getContext(), b1Var.f147486f.f147727b, false);
        } else if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "unsupported jump type", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "textInfo.jumpInfo.username \uff1a%s", v0Var.f147728c);
            com.tencent.mm.plugin.remittance.model.v0 v0Var2 = b1Var.f147486f;
            com.tencent.mm.wallet_core.ui.r1.d0(v0Var2.f147728c, v0Var2.f147729d, 0, 1000);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceDetailUI$44", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
