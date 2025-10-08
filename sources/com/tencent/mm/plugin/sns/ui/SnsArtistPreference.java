package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public final class SnsArtistPreference extends Preference {
    public final String K;
    public String L;
    public final int M;
    public final int N;
    public TextView P;
    public String Q;
    public final MMActivity R;

    public SnsArtistPreference(Context context) {
        this(context, null);
        this.R = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        SnsMethodCalculate.markStartTimeMs("onBindView", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
        super.F(view);
        this.P = (TextView) view.findViewById(R.id.a59);
        TextView textView = (TextView) view.findViewById(R.id.f39661rt);
        SnsMethodCalculate.markStartTimeMs("getmTitle", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
        String str = this.L;
        SnsMethodCalculate.markEndTimeMs("getmTitle", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
        textView.setText(str);
        TextView textView2 = (TextView) view.findViewById(R.id.o58);
        if (textView2 != null) {
            textView2.setVisibility(this.N);
            textView2.setText(this.K);
            int i16 = this.M;
            if (i16 != -1) {
                textView2.setBackgroundDrawable(is4.a.i(this.R, i16));
            }
        }
        T();
        SnsMethodCalculate.markEndTimeMs("onBindView", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("onCreateView", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        this.L = this.R.getString(R.string.iyg);
        layoutInflater.inflate(R.layout.byx, viewGroup2);
        SnsMethodCalculate.markEndTimeMs("onCreateView", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
        return viewG;
    }

    public void T() {
        String str;
        MMActivity mMActivity;
        SnsMethodCalculate.markStartTimeMs("updateArtistName", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
        if (this.P != null && (str = this.Q) != null && !str.equals("") && (mMActivity = this.R) != null) {
            this.P.setText(mMActivity.getString(R.string.iye, this.Q));
            this.P.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("updateArtistName", "com.tencent.mm.plugin.sns.ui.SnsArtistPreference");
    }

    public SnsArtistPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.R = (MMActivity) context;
    }

    public SnsArtistPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = "";
        this.M = -1;
        this.N = 8;
        this.P = null;
        this.Q = "";
        this.R = (MMActivity) context;
        this.G = R.layout.byv;
    }
}
