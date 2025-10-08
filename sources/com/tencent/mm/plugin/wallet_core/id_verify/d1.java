package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class d1 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f169338a;

    public d1(e1 e1Var) {
        this.f169338a = e1Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        Intent intent = new Intent();
        e1 e1Var = this.f169338a;
        if (i16 == 0) {
            intent.putExtra("rawUrl", e1Var.f169349d.getString(R.string.f49226ke2, com.tencent.mm.sdk.platformtools.k2.d()));
        } else if (i16 == 1) {
            WalletRealNameVerifyUI walletRealNameVerifyUI = e1Var.f169349d;
            if (walletRealNameVerifyUI.f169219p != null) {
                intent.putExtra("rawUrl", walletRealNameVerifyUI.getString(R.string.f49225ke1, com.tencent.mm.sdk.platformtools.k2.d(), e1Var.f169349d.f169219p.f169627s));
            }
        }
        intent.putExtra("showShare", false);
        intent.putExtra("allow_mix_content_mode", false);
        com.tencent.mm.wallet_core.ui.r1.W(e1Var.f169349d.getContext(), intent);
    }
}
