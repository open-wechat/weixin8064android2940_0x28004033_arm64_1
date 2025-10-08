package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletTextView;

/* loaded from: classes10.dex */
public class d5 {

    /* renamed from: a, reason: collision with root package name */
    public final View f168120a;

    /* renamed from: b, reason: collision with root package name */
    public final WalletTextView f168121b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f168122c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f168123d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f168124e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f168125f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f168126g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f168127h;

    /* renamed from: i, reason: collision with root package name */
    public final LinearLayout f168128i;

    /* renamed from: j, reason: collision with root package name */
    public final CdnImageView f168129j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanHomeUI f168130k;

    public d5(WalletLqtPlanHomeUI walletLqtPlanHomeUI, View view) {
        this.f168130k = walletLqtPlanHomeUI;
        this.f168120a = view;
        this.f168121b = (WalletTextView) view.findViewById(R.id.isz);
        ImageView imageView = (ImageView) view.findViewById(R.id.f42128it0);
        this.f168122c = imageView;
        this.f168127h = (TextView) view.findViewById(R.id.f42129it1);
        this.f168124e = (TextView) view.findViewById(R.id.isw);
        this.f168125f = (TextView) view.findViewById(R.id.isx);
        this.f168126g = (TextView) view.findViewById(R.id.isv);
        this.f168128i = (LinearLayout) view.findViewById(R.id.isu);
        this.f168129j = (CdnImageView) view.findViewById(R.id.ist);
        this.f168123d = (LinearLayout) view.findViewById(R.id.isy);
        int iB = is4.a.b(walletLqtPlanHomeUI.getContext(), 50);
        x8.q(imageView, iB, iB, iB, iB);
    }
}
