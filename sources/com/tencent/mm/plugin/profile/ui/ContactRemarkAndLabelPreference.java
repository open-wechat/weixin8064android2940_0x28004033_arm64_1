package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class ContactRemarkAndLabelPreference extends Preference {
    public TextView K;
    public TextView L;
    public TextView M;
    public final Context N;

    public ContactRemarkAndLabelPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    @Override // com.tencent.mm.ui.base.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(android.view.View r8) {
        /*
            r7 = this;
            r0 = 2131321430(0x7f096256, float:1.8261482E38)
            android.view.View r0 = r8.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r7.K = r0
            r0 = 2131317213(0x7f0951dd, float:1.825293E38)
            android.view.View r0 = r8.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r7.L = r0
            r0 = 2131310519(0x7f0937b7, float:1.8239352E38)
            android.view.View r0 = r8.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r7.M = r0
            android.widget.TextView r0 = r7.K
            android.content.Context r1 = r7.N
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L4f
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r0 != 0) goto L4f
            android.widget.TextView r0 = r7.K
            r0.setVisibility(r3)
            android.widget.TextView r0 = r7.K
            r0.setText(r2)
            android.widget.TextView r0 = r7.K
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            r4 = 2131165598(0x7f07019e, float:1.7945418E38)
            int r4 = is4.a.h(r1, r4)
            r0.width = r4
            android.widget.TextView r4 = r7.K
            r4.setLayoutParams(r0)
        L4f:
            android.widget.TextView r0 = r7.L
            r4 = 1
            if (r0 == 0) goto L82
            r0.setCompoundDrawablesWithIntrinsicBounds(r3, r3, r3, r3)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r0 != 0) goto L82
            android.widget.TextView r0 = r7.L
            r0.setVisibility(r3)
            android.widget.TextView r0 = r7.L
            java.lang.Class<x90.x> r5 = x90.x.class
            bv4.m r5 = bv4.n0.c(r5)
            x90.x r5 = (x90.x) r5
            android.widget.TextView r6 = r7.L
            float r6 = r6.getTextSize()
            w90.e r5 = (w90.e) r5
            r5.getClass()
            java.lang.String r5 = ""
            android.text.SpannableString r1 = com.tencent.mm.pluginsdk.ui.span.a0.j(r1, r5, r6)
            r0.setText(r1)
            r0 = r4
            goto L83
        L82:
            r0 = r3
        L83:
            android.widget.TextView r1 = r7.M
            if (r1 == 0) goto L99
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r1 != 0) goto L99
            r0 = r0 | 2
            android.widget.TextView r1 = r7.M
            r1.setVisibility(r3)
            android.widget.TextView r1 = r7.M
            r1.setText(r2)
        L99:
            r1 = 15
            if (r0 != r4) goto La8
            android.widget.TextView r2 = r7.L
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r2 = (android.widget.RelativeLayout.LayoutParams) r2
            r2.addRule(r1)
        La8:
            r2 = 2
            if (r0 != r2) goto Lba
            android.widget.TextView r0 = r7.M
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            r2 = 3
            r0.addRule(r2, r3)
            r0.addRule(r1)
        Lba:
            super.F(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.ContactRemarkAndLabelPreference.F(android.view.View):void");
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzw, viewGroup2);
        return viewG;
    }

    public ContactRemarkAndLabelPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = context;
        this.G = R.layout.byv;
    }
}
