package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.w1;
import rt.z;

/* loaded from: classes.dex */
public class TipSayingWidget extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f135998d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f135999e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f136000f;

    /* renamed from: g, reason: collision with root package name */
    public String f136001g;

    /* renamed from: h, reason: collision with root package name */
    public Chronometer f136002h;

    public TipSayingWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135998d = context;
        View viewInflate = View.inflate(context, R.layout.d18, this);
        this.f135999e = (ImageView) viewInflate.findViewById(R.id.m_5);
        this.f136000f = (TextView) viewInflate.findViewById(R.id.m_7);
        this.f136002h = (Chronometer) findViewById(R.id.bwf);
    }

    public void setCurSaying(String str) {
        if (x8.K0(str)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        ((w) ((z) n0.c(z.class))).da(this.f135999e, str, true);
        if (x8.K0(this.f136001g)) {
            this.f136001g = w1.s();
        }
        boolean zEquals = this.f136001g.equals(str);
        Context context = this.f135998d;
        if (zEquals) {
            this.f136000f.setText(context.getString(R.string.k1s, str));
            this.f136002h.setVisibility(0);
        } else {
            this.f136000f.setText(context.getString(R.string.k1s, str));
            this.f136002h.setVisibility(8);
        }
    }
}
