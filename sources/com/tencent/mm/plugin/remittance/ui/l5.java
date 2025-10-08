package com.tencent.mm.plugin.remittance.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class l5 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ m5 f148500d;

    public l5(m5 m5Var) {
        this.f148500d = m5Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        m5 m5Var = this.f148500d;
        if (itemId > m5Var.f148514d.size() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "menuItem.getItemId() > mTextInfoList.size() : %s , %s", Integer.valueOf(menuItem.getItemId()), Integer.valueOf(m5Var.f148514d.size()));
            return;
        }
        com.tencent.mm.plugin.remittance.model.e1 e1Var = (com.tencent.mm.plugin.remittance.model.e1) m5Var.f148514d.get(menuItem.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", " click option menu : %s ,type:%s", e1Var.f147501a, Integer.valueOf(e1Var.f147502b.f147726a));
        com.tencent.mm.plugin.remittance.model.v0 v0Var = e1Var.f147502b;
        int i17 = v0Var.f147726a;
        if (i17 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "textInfo.jumpInfo.url \uff1a%s", v0Var.f147727b);
            com.tencent.mm.wallet_core.ui.r1.Y(m5Var.f148515e.getContext(), e1Var.f147502b.f147727b, false);
        } else if (i17 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "textInfo.jumpInfo.username \uff1a%s", v0Var.f147728c);
            com.tencent.mm.plugin.remittance.model.v0 v0Var2 = e1Var.f147502b;
            com.tencent.mm.wallet_core.ui.r1.d0(v0Var2.f147728c, v0Var2.f147729d, 0, 1000);
        } else if (i17 != 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "unknow text info type", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
        }
    }
}
