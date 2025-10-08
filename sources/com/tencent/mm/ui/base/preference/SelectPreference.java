package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public class SelectPreference extends Preference {
    public View K;
    public TextView L;
    public String M;
    public boolean N;

    public SelectPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        M(8);
        ((WeImageView) view.findViewById(R.id.nh8)).setVisibility(this.N ? 0 : 8);
        this.L = (TextView) view.findViewById(R.id.f40666cu2);
        T(this.M);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.c0w, viewGroup2);
        this.K = viewG;
        return viewG;
    }

    public void T(String str) {
        this.M = str;
        if (this.L != null) {
            if (TextUtils.isEmpty(str)) {
                this.L.setVisibility(8);
                this.L.setText("");
            } else {
                this.L.setVisibility(0);
                this.L.setText(str);
            }
        }
    }

    public SelectPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
