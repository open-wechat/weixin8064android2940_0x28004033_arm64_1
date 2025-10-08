package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class y2 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f170772a;

    public y2(z2 z2Var) {
        this.f170772a = z2Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        Intent intent = new Intent();
        z2 z2Var = this.f170772a;
        if (i16 == 0) {
            intent.putExtra("rawUrl", z2Var.f170786d.getString(R.string.f49226ke2, com.tencent.mm.sdk.platformtools.k2.d()));
        } else if (i16 == 1) {
            WalletCardImportUI walletCardImportUI = z2Var.f170786d;
            if (walletCardImportUI.A != null) {
                intent.putExtra("rawUrl", walletCardImportUI.getString(R.string.f49225ke1, com.tencent.mm.sdk.platformtools.k2.d(), z2Var.f170786d.A.f169627s));
            }
        }
        intent.putExtra("showShare", false);
        com.tencent.mm.wallet_core.ui.r1.W(z2Var.f170786d.getContext(), intent);
    }
}
