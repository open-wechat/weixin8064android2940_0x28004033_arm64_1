package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class u0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169481d;

    public u0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI) {
        this.f169481d = switchRealnameVerifyModeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        long jI1 = x8.i1();
        SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI = this.f169481d;
        com.tencent.mm.wallet_core.ui.r1.t0(18, 1, jI1, switchRealnameVerifyModeUI.f169205z);
        com.tencent.mm.wallet_core.ui.r1.Y(switchRealnameVerifyModeUI.getContext(), switchRealnameVerifyModeUI.f169201v, false);
        return true;
    }
}
