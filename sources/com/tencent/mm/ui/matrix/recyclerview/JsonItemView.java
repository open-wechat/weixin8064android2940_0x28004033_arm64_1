package com.tencent.mm.ui.matrix.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class JsonItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f195971d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f195972e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f195973f;

    public JsonItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CharSequence getRightText() {
        return this.f195972e.getText();
    }

    public void setIconClickListener(View.OnClickListener onClickListener) {
        this.f195973f.setOnClickListener(onClickListener);
    }

    public void setRightColor(int i16) {
        this.f195972e.setTextColor(i16);
    }

    public void setTextSize(float f16) {
    }

    public JsonItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f195971d = context;
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.bmn, (ViewGroup) this, true);
        this.f195972e = (TextView) findViewById(R.id.opg);
        this.f195973f = (ImageView) findViewById(R.id.hlr);
    }
}
