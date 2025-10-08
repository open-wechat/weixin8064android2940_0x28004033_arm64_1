package com.tencent.mm.plugin.wallet_core.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e1 implements a4 {

    /* renamed from: a */
    public final /* synthetic */ WalletBankcardIdUI f170212a;

    public e1(WalletBankcardIdUI walletBankcardIdUI) {
        this.f170212a = walletBankcardIdUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.a4
    public void onClick(View view) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.WalletInputCardIDUI", "hy: clickable span on click", null);
        int i16 = WalletBankcardIdUI.f169828s;
        WalletBankcardIdUI walletBankcardIdUI = this.f170212a;
        LayoutInflater layoutInflater = (LayoutInflater) walletBankcardIdUI.getContext().getSystemService("layout_inflater");
        TextView textView = (TextView) layoutInflater.inflate(R.layout.bk3, (ViewGroup) null);
        textView.setText(walletBankcardIdUI.getString(R.string.kje));
        int dimensionPixelSize = layoutInflater.getContext().getResources().getDimensionPixelSize(R.dimen.hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        tw4.e1.v(walletBankcardIdUI.getContext(), walletBankcardIdUI.getString(R.string.kjd), walletBankcardIdUI.getString(R.string.kmf), textView, new k1(walletBankcardIdUI));
    }
}
