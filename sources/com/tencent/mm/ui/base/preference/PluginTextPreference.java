package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class PluginTextPreference extends Preference {
    public ImageView K;
    public TextView L;
    public int M;
    public String N;
    public final int P;
    public int Q;

    public PluginTextPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        this.K = imageView;
        imageView.setImageResource(this.M);
        this.K.setVisibility(this.Q);
        TextView textView = (TextView) view.findViewById(R.id.o57);
        this.L = textView;
        textView.setText(this.N);
        this.L.setTextColor(this.P);
    }

    public PluginTextPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PluginTextPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = null;
        this.L = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261596z);
        this.G = typedArrayObtainStyledAttributes.getResourceId(1, R.layout.bzt);
        this.M = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.N = typedArrayObtainStyledAttributes.getString(2);
        this.P = typedArrayObtainStyledAttributes.getColor(3, -7039852);
        typedArrayObtainStyledAttributes.recycle();
    }
}
