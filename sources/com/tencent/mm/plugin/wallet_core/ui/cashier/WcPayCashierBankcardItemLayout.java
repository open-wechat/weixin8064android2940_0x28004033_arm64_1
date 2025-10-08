package com.tencent.mm.plugin.wallet_core.ui.cashier;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.FavourLayout;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;

/* loaded from: classes10.dex */
public class WcPayCashierBankcardItemLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public CdnImageView f170151d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f170152e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170153f;

    /* renamed from: g, reason: collision with root package name */
    public RadioButton f170154g;

    /* renamed from: h, reason: collision with root package name */
    public FavourLayout f170155h;

    public WcPayCashierBankcardItemLayout(Context context) {
        super(context);
        a();
    }

    public final void a() {
        View.inflate(getContext(), R.layout.d8z, this);
        this.f170151d = (CdnImageView) findViewById(R.id.pol);
        this.f170152e = (TextView) findViewById(R.id.pon);
        this.f170153f = (TextView) findViewById(R.id.poo);
        this.f170154g = (RadioButton) findViewById(R.id.pos);
        this.f170155h = (FavourLayout) findViewById(R.id.poq);
    }

    public WcPayCashierBankcardItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public WcPayCashierBankcardItemLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
