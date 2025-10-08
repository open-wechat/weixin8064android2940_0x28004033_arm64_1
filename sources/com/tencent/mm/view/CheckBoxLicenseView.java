package com.tencent.mm.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import s65.v;

/* loaded from: classes.dex */
public class CheckBoxLicenseView extends LinearLayout {

    /* renamed from: d */
    public CompoundButton.OnCheckedChangeListener f199983d;

    /* renamed from: e */
    public View.OnClickListener f199984e;

    public CheckBoxLicenseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void setCheckStateChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f199983d = onCheckedChangeListener;
        ((CheckBox) findViewById(R.id.o2l)).setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public void setLicenseClickListener(View.OnClickListener onClickListener) {
        TextView textView = (TextView) findViewById(R.id.o2o);
        this.f199984e = onClickListener;
        textView.setOnClickListener(onClickListener);
    }

    public void setTermText(CharSequence charSequence) {
        ((TextView) findViewById(R.id.o2o)).setText(charSequence);
    }

    public void setTermTip(CharSequence charSequence) {
        ((TextView) findViewById(R.id.o2n)).setText(charSequence);
    }

    public CheckBoxLicenseView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View viewInflate = View.inflate(getContext(), R.layout.zw, this);
        View viewFindViewById = viewInflate.findViewById(R.id.o2k);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.o2l);
        TextView textView = (TextView) viewInflate.findViewById(R.id.o2o);
        viewFindViewById.setOnClickListener(new v(this, checkBox));
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f199983d;
        if (onCheckedChangeListener != null) {
            checkBox.setOnCheckedChangeListener(onCheckedChangeListener);
        }
        View.OnClickListener onClickListener = this.f199984e;
        if (onClickListener != null) {
            textView.setOnClickListener(onClickListener);
        }
    }
}
