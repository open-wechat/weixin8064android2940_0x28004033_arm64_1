package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class m implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ PersonalPayRemittanceUI f148507a;

    public m(PersonalPayRemittanceUI personalPayRemittanceUI) {
        this.f148507a = personalPayRemittanceUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PersonalPayRemittanceUI", "click pay button", null);
        PersonalPayRemittanceUI personalPayRemittanceUI = this.f148507a;
        personalPayRemittanceUI.f147794t.alive();
        personalPayRemittanceUI.addSceneEndListener(4304);
        personalPayRemittanceUI.doSceneProgress(new com.tencent.mm.plugin.remittance.model.g0(personalPayRemittanceUI.f147782e, personalPayRemittanceUI.f147783f, personalPayRemittanceUI.f147784g), false);
        personalPayRemittanceUI.showLoading();
        com.tencent.mm.ui.widget.dialog.o3 o3Var = personalPayRemittanceUI.f147791q;
        if (o3Var != null) {
            personalPayRemittanceUI.f147793s = false;
            o3Var.z();
            personalPayRemittanceUI.f147791q = null;
        }
    }
}
