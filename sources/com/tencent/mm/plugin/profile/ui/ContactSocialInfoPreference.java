package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import is4.a;

/* loaded from: classes.dex */
public class ContactSocialInfoPreference extends Preference {
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public ImageView N;
    public ImageView P;
    public ImageView Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public TextView X;

    public ContactSocialInfoPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = 8;
        this.S = 8;
        this.T = 8;
        this.U = 8;
        this.V = 8;
        this.W = 8;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.K = (ImageView) view.findViewById(R.id.h_3);
        this.L = (ImageView) view.findViewById(R.id.h_9);
        this.M = (ImageView) view.findViewById(R.id.h9x);
        this.N = (ImageView) view.findViewById(R.id.h9_);
        this.P = (ImageView) view.findViewById(R.id.h9i);
        this.Q = (ImageView) view.findViewById(R.id.f41771ha0);
        this.X = (TextView) view.findViewById(R.id.obc);
        ImageView imageView = this.K;
        if (imageView != null) {
            imageView.setVisibility(this.R);
        }
        ImageView imageView2 = this.L;
        if (imageView2 != null) {
            imageView2.setVisibility(this.S);
        }
        ImageView imageView3 = this.M;
        if (imageView3 != null) {
            imageView3.setVisibility(this.T);
        }
        ImageView imageView4 = this.N;
        if (imageView4 != null) {
            imageView4.setVisibility(this.U);
        }
        ImageView imageView5 = this.P;
        if (imageView5 != null) {
            imageView5.setVisibility(this.V);
        }
        TextView textView = this.X;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = a.h(this.f186180d, R.dimen.f36598f7);
            this.X.setLayoutParams(layoutParams);
        }
        ImageView imageView6 = this.Q;
        if (imageView6 != null) {
            imageView6.setVisibility(this.W);
        }
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.f45309c00, viewGroup2);
        return viewG;
    }

    public ContactSocialInfoPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.R = 8;
        this.S = 8;
        this.T = 8;
        this.U = 8;
        this.V = 8;
        this.W = 8;
        this.G = R.layout.byv;
    }
}
