package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class CheckPreference extends Preference {
    public boolean K;
    public CheckBox L;
    public TextView M;
    public int N;
    public String P;
    public int Q;
    public int R;

    public CheckPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.btf);
        this.L = checkBox;
        checkBox.setChecked(this.K);
        TextView textView = (TextView) view.findViewById(R.id.o_v);
        this.M = textView;
        String str = this.P;
        int i16 = this.N;
        this.N = i16;
        this.P = str;
        if (textView != null) {
            if (i16 > 0) {
                textView.setBackgroundResource(i16);
            }
            if (!TextUtils.isEmpty(this.P)) {
                this.M.setText(this.P);
            }
        }
        int i17 = this.Q;
        this.Q = i17;
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setVisibility(i17);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.L.getLayoutParams();
        int i18 = this.R;
        if (-1 != i18) {
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, i18, layoutParams.bottomMargin);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        return super.G(viewGroup);
    }

    public CheckPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = false;
        this.N = -1;
        this.P = "";
        this.Q = 8;
        this.R = -1;
        this.G = R.layout.f45317c12;
    }
}
