package gq2;

import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthUI;

/* loaded from: classes10.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FingerPrintAuthUI f255435d;

    public t(FingerPrintAuthUI fingerPrintAuthUI) {
        this.f255435d = fingerPrintAuthUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.wallet_core.a.c(this.f255435d, new Bundle(), 2000);
        return false;
    }
}
