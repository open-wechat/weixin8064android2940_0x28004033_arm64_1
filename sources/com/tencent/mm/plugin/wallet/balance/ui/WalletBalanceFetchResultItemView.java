package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class WalletBalanceFetchResultItemView extends LinearLayout {

    /* renamed from: d */
    public TextView f167741d;

    /* renamed from: e */
    public TextView f167742e;

    /* renamed from: f */
    public final boolean f167743f;

    public WalletBalanceFetchResultItemView(Context context, boolean z16) {
        super(context);
        this.f167743f = false;
        this.f167743f = z16;
        a();
    }

    public final void a() {
        if (this.f167743f) {
            View.inflate(getContext(), R.layout.jr, this);
        } else {
            View.inflate(getContext(), R.layout.jq, this);
        }
        this.f167741d = (TextView) findViewById(R.id.axa);
        this.f167742e = (TextView) findViewById(R.id.ax_);
    }

    public void b(int i16, CharSequence charSequence) {
        c(getContext().getString(i16), charSequence, "", "", false);
    }

    public void c(String str, CharSequence charSequence, String str2, String str3, boolean z16) {
        this.f167741d.setText(str);
        if (!x8.K0(str2)) {
            this.f167741d.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(str2, true));
        }
        if (z16) {
            TextView textView = this.f167742e;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = getContext();
            float textSize = this.f167742e.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, charSequence, textSize));
        } else {
            this.f167742e.setText(charSequence);
        }
        if (x8.K0(str3)) {
            return;
        }
        this.f167742e.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(str3, true));
    }

    public void d(String str, CharSequence charSequence, int i16, int i17, boolean z16) {
        this.f167741d.setText(str);
        if (i16 != -1) {
            this.f167741d.setTextColor(i16);
        }
        if (z16) {
            TextView textView = this.f167742e;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = getContext();
            float textSize = this.f167742e.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, charSequence, textSize));
        } else {
            this.f167742e.setText(charSequence);
        }
        if (i17 != -1) {
            this.f167742e.setTextColor(i17);
        }
    }

    public WalletBalanceFetchResultItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f167743f = false;
        a();
    }

    public WalletBalanceFetchResultItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f167743f = false;
        a();
    }
}
