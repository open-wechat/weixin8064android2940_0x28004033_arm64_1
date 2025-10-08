package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.c2;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.r1;
import dy2.h;
import rt.z;
import wq4.jn3;

/* loaded from: classes4.dex */
public class HoneyPayCardLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f133814d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f133815e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f133816f;

    /* renamed from: g, reason: collision with root package name */
    public WalletTextView f133817g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f133818h;

    /* renamed from: i, reason: collision with root package name */
    public CdnImageView f133819i;

    public HoneyPayCardLayout(Context context) {
        super(context);
        a();
    }

    public final void a() {
        View viewInflate = View.inflate(getContext(), R.layout.bji, this);
        this.f133814d = (ImageView) viewInflate.findViewById(R.id.h2m);
        this.f133817g = (WalletTextView) viewInflate.findViewById(R.id.h2r);
        this.f133815e = (TextView) viewInflate.findViewById(R.id.h2t);
        this.f133816f = (TextView) viewInflate.findViewById(R.id.h2s);
        this.f133818h = (TextView) viewInflate.findViewById(R.id.h2o);
        this.f133819i = (CdnImageView) viewInflate.findViewById(R.id.h2n);
        this.f133817g.b();
    }

    public void setCardRecord(jn3 jn3Var) {
        String str = jn3Var.f402571i;
        this.f133818h.setText(jn3Var.f402572m);
        if (!x8.K0(jn3Var.f402574o)) {
            this.f133819i.b(jn3Var.f402574o, 0, 0, h.c(jn3Var.f402573n));
        }
        ((w) ((z) n0.c(z.class))).ma(this.f133814d, jn3Var.f402566d, 0.06f);
        r1.v0(this.f133815e, jn3Var.f402566d, 10);
        this.f133817g.setText(h.a(jn3Var.f402567e));
        int i16 = jn3Var.f402568f;
        if (i16 == 0) {
            this.f133816f.setTextColor(getResources().getColor(R.color.f35367a7));
            this.f133816f.setText(R.string.fxt);
            return;
        }
        if (i16 != 1) {
            m2.s("MicroMsg.HoneyPayCardLayout", "unknown rcvd: %s", Integer.valueOf(i16));
            return;
        }
        long j16 = 0;
        if (jn3Var.f402570h != 0) {
            m2.j("MicroMsg.HoneyPayCardLayout", "show check detail", null);
            this.f133816f.setText("");
            return;
        }
        long j17 = jn3Var.f402569g;
        if (j17 < 0) {
            m2.s("MicroMsg.HoneyPayCardLayout", "unused quota wrong: %s", Long.valueOf(j17));
        } else {
            j16 = j17;
        }
        this.f133816f.setText(getContext().getString(R.string.fxs, c2.b() + h.a(j16)));
    }

    public HoneyPayCardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public HoneyPayCardLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }
}
