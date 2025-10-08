package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class h2 implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f170267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i2 f170268b;

    public h2(i2 i2Var, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f170268b = i2Var;
        this.f170267a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) {
        com.tencent.mm.ui.widget.picker.b0 b0Var = this.f170267a;
        b0Var.d();
        i2 i2Var = this.f170268b;
        if (z16) {
            String str = (String) obj;
            i2Var.f170295d.O1.setText(str);
            WalletCardElementUI walletCardElementUI = i2Var.f170295d;
            boolean z17 = !str.equals(walletCardElementUI.getString(R.string.kki));
            Iterator it = ((ArrayList) walletCardElementUI.P1).iterator();
            while (it.hasNext()) {
                ElementQuery elementQuery = (ElementQuery) it.next();
                if (!z17 || !elementQuery.b()) {
                    if (!z17) {
                        if (2 == elementQuery.f169626r) {
                        }
                    }
                }
                walletCardElementUI.X = elementQuery;
                walletCardElementUI.T6(false);
            }
        }
        i2Var.f170295d.Q1 = b0Var.b();
    }
}
