package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class RadioCheckPreference extends Preference {
    public CheckBox K;
    public TextView L;
    public int M;
    public String N;
    public int P;
    public final int Q;

    public RadioCheckPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        M(8);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.lhx);
        this.K = checkBox;
        checkBox.setChecked(false);
        TextView textView = (TextView) view.findViewById(R.id.o_v);
        this.L = textView;
        String str = this.N;
        int i16 = this.M;
        this.M = i16;
        this.N = str;
        if (textView != null) {
            if (i16 > 0) {
                textView.setBackgroundResource(i16);
            }
            if (!TextUtils.isEmpty(this.N)) {
                this.L.setText(this.N);
            }
        }
        int i17 = this.P;
        this.P = i17;
        TextView textView2 = this.L;
        if (textView2 != null) {
            textView2.setVisibility(i17);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.K.getLayoutParams();
        int i18 = this.Q;
        if (-1 != i18) {
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, i18, layoutParams.bottomMargin);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.c17, viewGroup2);
        return viewG;
    }

    public RadioCheckPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = -1;
        this.N = "";
        this.P = 8;
        this.Q = -1;
        this.G = R.layout.byv;
    }
}
