package com.tencent.mm.ui.contact;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class DomainMailListPreference extends Preference {
    public String K;
    public String L;
    public TextView M;
    public TextView N;
    public TextView P;
    public TextView Q;

    public DomainMailListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = "";
        this.L = "";
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.M = (TextView) view.findViewById(R.id.obc);
        this.N = (TextView) view.findViewById(R.id.g6l);
        this.P = (TextView) view.findViewById(R.id.mfw);
        this.Q = (TextView) view.findViewById(R.id.o5z);
        TextView textView = this.M;
        String str = this.K;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        String[] strArrSplit = this.L.split(";");
        String str2 = this.L;
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() <= 0) {
            this.N.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(8);
        } else {
            if (strArrSplit.length > 0) {
                this.N.setVisibility(0);
                TextView textView2 = this.N;
                String str3 = strArrSplit[0];
                if (str3 == null) {
                    str3 = "";
                }
                textView2.setText(str3);
            } else {
                this.N.setVisibility(8);
            }
            if (strArrSplit.length > 1) {
                this.P.setVisibility(0);
                TextView textView3 = this.P;
                String str4 = strArrSplit[1];
                if (str4 == null) {
                    str4 = "";
                }
                textView3.setText(str4);
            } else {
                this.P.setVisibility(8);
            }
            if (strArrSplit.length > 2) {
                this.Q.setVisibility(0);
                TextView textView4 = this.Q;
                String str5 = strArrSplit[2];
                textView4.setText(str5 != null ? str5 : "");
            } else {
                this.Q.setVisibility(8);
            }
        }
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzd, viewGroup2);
        return viewG;
    }

    public DomainMailListPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = "";
    }
}
