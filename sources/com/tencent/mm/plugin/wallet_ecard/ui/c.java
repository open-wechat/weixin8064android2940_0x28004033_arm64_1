package com.tencent.mm.plugin.wallet_ecard.ui;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f171002a;

    public c(WalletECardBindCardListUI walletECardBindCardListUI, View view) {
        this.f171002a = (TextView) view.findViewById(R.id.d5q);
        ImageView imageView = (ImageView) view.findViewById(R.id.d5p);
        Drawable drawable = imageView.getDrawable();
        y3.b.h(drawable, ColorStateList.valueOf(a3.f181964e.getColor(R.color.f36137vo)));
        imageView.setImageDrawable(drawable);
    }
}
