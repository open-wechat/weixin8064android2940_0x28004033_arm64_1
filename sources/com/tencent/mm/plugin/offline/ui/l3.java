package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class l3 extends z2 {

    /* renamed from: g */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143862g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(walletOfflineCoinPurseUI);
        this.f143862g = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.plugin.offline.ui.z2
    public void a() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143862g;
        walletOfflineCoinPurseUI.X = (LinearLayout) walletOfflineCoinPurseUI.findViewById(R.id.pcx);
        this.f143963d = (TextView) walletOfflineCoinPurseUI.X.findViewById(R.id.dlx);
        this.f143964e = (TextView) walletOfflineCoinPurseUI.X.findViewById(R.id.dlz);
        this.f143965f = (ImageView) walletOfflineCoinPurseUI.X.findViewById(R.id.dly);
        walletOfflineCoinPurseUI.X.setOnClickListener(new k3(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "f2fhongbaoreddot";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f143862g.X;
    }
}
