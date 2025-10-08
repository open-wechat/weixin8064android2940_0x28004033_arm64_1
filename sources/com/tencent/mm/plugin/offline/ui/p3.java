package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class p3 extends z2 {

    /* renamed from: g */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143896g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(walletOfflineCoinPurseUI);
        this.f143896g = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.plugin.offline.ui.z2
    public void a() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143896g;
        walletOfflineCoinPurseUI.Y = (LinearLayout) walletOfflineCoinPurseUI.findViewById(R.id.pd4);
        this.f143963d = (TextView) walletOfflineCoinPurseUI.Y.findViewById(R.id.leq);
        this.f143964e = (TextView) walletOfflineCoinPurseUI.Y.findViewById(R.id.les);
        this.f143965f = (ImageView) walletOfflineCoinPurseUI.Y.findViewById(R.id.ler);
        walletOfflineCoinPurseUI.Y.setOnClickListener(new o3(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "rewardcodereddot";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f143896g.Y;
    }
}
