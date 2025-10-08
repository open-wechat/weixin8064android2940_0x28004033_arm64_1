package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class b3 extends z2 {

    /* renamed from: g */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143794g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(walletOfflineCoinPurseUI);
        this.f143794g = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.plugin.offline.ui.z2
    public void a() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143794g;
        walletOfflineCoinPurseUI.W = (LinearLayout) walletOfflineCoinPurseUI.findViewById(R.id.pcs);
        this.f143963d = (TextView) walletOfflineCoinPurseUI.W.findViewById(R.id.aq);
        this.f143964e = (TextView) walletOfflineCoinPurseUI.W.findViewById(R.id.b1);
        this.f143965f = (ImageView) walletOfflineCoinPurseUI.W.findViewById(R.id.b0);
        walletOfflineCoinPurseUI.W.setOnClickListener(new a3(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "grouppayreddot";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f143794g.W;
    }
}
