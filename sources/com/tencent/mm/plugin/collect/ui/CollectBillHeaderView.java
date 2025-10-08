package com.tencent.mm.plugin.collect.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.wallet_core.ui.WalletTextView;

/* loaded from: classes10.dex */
public class CollectBillHeaderView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f90923d;

    /* renamed from: e, reason: collision with root package name */
    public WalletTextView f90924e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f90925f;

    public CollectBillHeaderView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = ad.b(context).inflate(R.layout.f44741z0, this);
        this.f90923d = (TextView) viewInflate.findViewById(R.id.c1o);
        this.f90924e = (WalletTextView) viewInflate.findViewById(R.id.c1q);
        this.f90925f = (TextView) viewInflate.findViewById(R.id.c1p);
    }

    public CollectBillHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public CollectBillHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
