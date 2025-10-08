package com.tencent.mm.plugin.wallet.pwd.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes4.dex */
public class RadioBelowSummarytAndIconPreference extends Preference {
    public View K;
    public LinearLayout L;
    public ImageView M;
    public View N;
    public int P;
    public View.OnClickListener Q;

    public RadioBelowSummarytAndIconPreference(Context context) {
        super(context);
        this.P = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    @Override // com.tencent.mm.ui.base.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(android.view.View r5) {
        /*
            r4 = this;
            super.F(r5)
            r0 = 8
            r4.M(r0)
            android.widget.ImageView r1 = r4.M
            if (r1 == 0) goto L33
            android.view.View$OnClickListener r2 = r4.Q
            if (r2 == 0) goto L33
            int r2 = r4.P
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r2 != 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 != 0) goto L33
            r1.setImageResource(r2)
            android.widget.ImageView r1 = r4.M
            com.tencent.mm.plugin.wallet.pwd.ui.a r2 = new com.tencent.mm.plugin.wallet.pwd.ui.a
            r2.<init>(r4, r5)
            r1.post(r2)
            android.view.View r5 = r4.N
            com.tencent.mm.plugin.wallet.pwd.ui.b r1 = new com.tencent.mm.plugin.wallet.pwd.ui.b
            r1.<init>(r4)
            r5.setOnClickListener(r1)
            goto L38
        L33:
            if (r1 == 0) goto L38
            r1.setVisibility(r0)
        L38:
            android.widget.LinearLayout r5 = r4.L
            if (r5 == 0) goto L50
            int r1 = r4.H
            if (r1 == 0) goto L4d
            r5.removeAllViews()
            int r5 = r4.H
            android.widget.LinearLayout r0 = r4.L
            android.content.Context r1 = r4.f186180d
            android.view.View.inflate(r1, r5, r0)
            goto L50
        L4d:
            r5.setVisibility(r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pwd.ui.RadioBelowSummarytAndIconPreference.F(android.view.View):void");
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.K == null) {
            View viewG = super.G(viewGroup);
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            this.L = (LinearLayout) viewG.findViewById(android.R.id.widget_frame);
            View.inflate(this.f186180d, R.layout.f45320c15, viewGroup2);
            this.M = (ImageView) viewGroup2.findViewById(R.id.nsd);
            this.N = viewGroup2.findViewById(R.id.nsb);
            this.K = viewG;
        }
        return this.K;
    }

    public RadioBelowSummarytAndIconPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P = 0;
    }

    public RadioBelowSummarytAndIconPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.P = 0;
        this.G = R.layout.byv;
    }
}
