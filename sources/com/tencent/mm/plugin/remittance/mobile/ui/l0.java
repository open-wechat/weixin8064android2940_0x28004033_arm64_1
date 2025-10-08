package com.tencent.mm.plugin.remittance.mobile.ui;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import wq4.kt3;

/* loaded from: classes10.dex */
public class l0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f147380d;

    public l0(m0 m0Var) {
        this.f147380d = m0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        m0 m0Var = this.f147380d;
        if (itemId >= m0Var.f147383d.f147278s.f396320i.size() || menuItem.getItemId() < 0) {
            m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "menuItem click menuItem.getItemId() illegal", null);
        } else {
            com.tencent.mm.wallet_core.model.f0.c(m0Var.f147383d.getContext(), (kt3) m0Var.f147383d.f147278s.f396320i.get(menuItem.getItemId()), null, new k0(this));
            m2.j("MicroMsg.mobileRemit.MobileRemitNumberInputUI", "menuItem click JumpItem:%s", com.tencent.mm.wallet_core.model.f0.e((kt3) m0Var.f147383d.f147278s.f396320i.get(menuItem.getItemId())));
        }
    }
}
