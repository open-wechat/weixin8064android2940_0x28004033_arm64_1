package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class j3 extends z2 {

    /* renamed from: g */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143844g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        super(walletOfflineCoinPurseUI);
        this.f143844g = walletOfflineCoinPurseUI;
    }

    @Override // com.tencent.mm.plugin.offline.ui.z2
    public void a() {
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143844g;
        walletOfflineCoinPurseUI.V = (LinearLayout) walletOfflineCoinPurseUI.findViewById(R.id.pcw);
        this.f143963d = (TextView) walletOfflineCoinPurseUI.V.findViewById(R.id.dm6);
        this.f143964e = (TextView) walletOfflineCoinPurseUI.V.findViewById(R.id.dm8);
        this.f143965f = (ImageView) walletOfflineCoinPurseUI.V.findViewById(R.id.dm7);
        walletOfflineCoinPurseUI.V.setOnClickListener(new i3(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "facingreceivereddot";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f143844g.V;
    }
}
