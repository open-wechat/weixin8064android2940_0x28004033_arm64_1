package com.tencent.mm.plugin.wallet_core.ui.cashier;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.a3;
import is4.a;
import vf4.j;

/* loaded from: classes10.dex */
public class WcPayCashierDetailItemLayout extends LinearLayout {

    /* renamed from: h, reason: collision with root package name */
    public static final int f170156h = a.b(a3.f181960a, 288);

    /* renamed from: i, reason: collision with root package name */
    public static final int f170157i = a.b(a3.f181960a, 20);

    /* renamed from: m, reason: collision with root package name */
    public static final int f170158m = a.b(a3.f181960a, 11);

    /* renamed from: d, reason: collision with root package name */
    public TextView f170159d;

    /* renamed from: e, reason: collision with root package name */
    public CdnImageView f170160e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170161f;

    /* renamed from: g, reason: collision with root package name */
    public CdnImageView f170162g;

    public WcPayCashierDetailItemLayout(Context context) {
        super(context);
        b();
    }

    public void a() {
        if (this.f170161f.getVisibility() != 8) {
            post(new j(this));
        }
    }

    public final void b() {
        View.inflate(getContext(), R.layout.f45620d90, this);
        this.f170159d = (TextView) findViewById(R.id.ppg);
        this.f170160e = (CdnImageView) findViewById(R.id.pph);
        this.f170161f = (TextView) findViewById(R.id.ppj);
        CdnImageView cdnImageView = (CdnImageView) findViewById(R.id.ppi);
        this.f170162g = cdnImageView;
        Drawable drawable = cdnImageView.getDrawable();
        if (drawable != null) {
            drawable.setColorFilter(getResources().getColor(R.color.BW_50), PorterDuff.Mode.SRC_ATOP);
        }
    }

    public WcPayCashierDetailItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public WcPayCashierDetailItemLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        b();
    }
}
