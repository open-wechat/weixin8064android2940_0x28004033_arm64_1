package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public class IconMsgPreference extends Preference {
    public final String K;
    public final int L;
    public final int M;
    public final int N;
    public final int P;
    public final Context Q;
    public final String R;

    public IconMsgPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        if (imageView != null) {
            int i16 = this.f186187n;
            if (i16 != 0) {
                imageView.setImageResource(i16);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jlx);
        int i17 = this.P;
        if (i17 != -1) {
            linearLayout.setMinimumHeight(i17);
        }
        TextView textView = (TextView) view.findViewById(R.id.o58);
        if (textView != null) {
            textView.setVisibility(this.M);
            textView.setText(this.K);
            int i18 = this.L;
            if (i18 != -1) {
                textView.setBackgroundDrawable(is4.a.i(this.Q, i18));
            }
        }
        ((ImageView) view.findViewById(R.id.o4r)).setVisibility(this.N);
        ((ViewGroup) view.findViewById(R.id.m4_)).setVisibility(0);
        TextView textView2 = (TextView) view.findViewById(R.id.o59);
        String str = this.R;
        if (x8.K0(str)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.c09, viewGroup2);
        viewG.setMinimumHeight(viewG.getResources().getDimensionPixelSize(R.dimen.f36734j2));
        return viewG;
    }

    public IconMsgPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = -1;
        this.M = 8;
        this.N = 8;
        this.P = -1;
        this.R = "";
        this.Q = context;
        this.G = R.layout.byv;
    }
}
