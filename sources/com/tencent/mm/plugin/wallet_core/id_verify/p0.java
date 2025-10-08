package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class p0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169437d;

    public p0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI) {
        this.f169437d = switchRealnameVerifyModeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI = this.f169437d;
        com.tencent.mm.wallet_core.h process = switchRealnameVerifyModeUI.getProcess();
        if (process == null) {
            switchRealnameVerifyModeUI.finish();
            return false;
        }
        com.tencent.mm.wallet_core.ui.r1.t0(14, 1, x8.i1(), switchRealnameVerifyModeUI.f169205z);
        process.c(switchRealnameVerifyModeUI, 0);
        return true;
    }
}
