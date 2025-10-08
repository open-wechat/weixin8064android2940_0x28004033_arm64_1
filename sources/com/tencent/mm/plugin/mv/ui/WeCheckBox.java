package com.tencent.mm.plugin.mv.ui;

import android.content.Context;
import android.util.AttributeSet;
import bb3.i1;
import bb3.j1;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public class WeCheckBox extends WeImageView {

    /* renamed from: r */
    public boolean f142077r;

    public WeCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f142077r = false;
    }

    public void setChecked(boolean z16) {
        this.f142077r = z16;
        if (z16) {
            setImageResource(R.raw.icons_outlined_pause_white);
        } else {
            setImageResource(R.raw.icons_outlined_playbtn_white);
        }
    }

    public void setOnCheckedChangeListener(j1 j1Var) {
        super.setOnClickListener(new i1(this, j1Var));
    }

    public WeCheckBox(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f142077r = false;
    }
}
