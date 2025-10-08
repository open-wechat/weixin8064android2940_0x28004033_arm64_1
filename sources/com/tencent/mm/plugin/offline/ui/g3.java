package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class g3 extends z2 {

    /* renamed from: g */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143825g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(walletOfflineCoinPurseUI);
        this.f143825g = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.plugin.offline.ui.z2
    public void a() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143825g;
        walletOfflineCoinPurseUI.Z = (LinearLayout) walletOfflineCoinPurseUI.findViewById(R.id.pct);
        this.f143963d = (TextView) walletOfflineCoinPurseUI.Z.findViewById(R.id.adp);
        this.f143964e = (TextView) walletOfflineCoinPurseUI.Z.findViewById(R.id.ads);
        this.f143965f = (ImageView) walletOfflineCoinPurseUI.Z.findViewById(R.id.adr);
        walletOfflineCoinPurseUI.Z.setOnClickListener(new f3(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "transfertoreddot";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f143825g.Z;
    }
}
