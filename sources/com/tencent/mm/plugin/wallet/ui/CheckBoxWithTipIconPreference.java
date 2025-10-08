package com.tencent.mm.plugin.wallet.ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes.dex */
public class CheckBoxWithTipIconPreference extends CheckBoxPreference {
    public TextView W;
    public int X;
    public String Y;
    public int Z;

    public CheckBoxWithTipIconPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.W = (TextView) view.findViewById(R.id.o_v);
        X(this.Y, this.X);
        Y(this.Z);
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public void X(String str, int i16) {
        this.X = i16;
        this.Y = str;
        TextView textView = this.W;
        if (textView != null) {
            if (i16 > 0) {
                textView.setBackgroundResource(i16);
            }
            if (TextUtils.isEmpty(this.Y)) {
                return;
            }
            this.W.setText(this.Y);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.CheckBoxPreference
    public void Y(int i16) {
        this.Z = i16;
        TextView textView = this.W;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public CheckBoxWithTipIconPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.X = -1;
        this.Y = "";
        this.Z = 8;
        this.G = R.layout.c16;
    }
}
