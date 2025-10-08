package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;

/* loaded from: classes10.dex */
public class f implements d {

    /* renamed from: a, reason: collision with root package name */
    public final CdnImageView f171004a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f171005b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f171006c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletECardBindCardListUI f171007d;

    public f(WalletECardBindCardListUI walletECardBindCardListUI, View view) {
        this.f171007d = walletECardBindCardListUI;
        this.f171004a = (CdnImageView) view.findViewById(R.id.afk);
        this.f171005b = (TextView) view.findViewById(R.id.afn);
        this.f171006c = (TextView) view.findViewById(R.id.afm);
    }
}
