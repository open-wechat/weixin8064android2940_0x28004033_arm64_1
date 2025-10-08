package com.tencent.mm.plugin.nearlife.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class NearPoiHeader extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f143465d;

    public NearPoiHeader(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View viewInflate = View.inflate(context, R.layout.c5u, this);
        this.f143465d = (TextView) viewInflate.findViewById(R.id.i16);
    }

    public void setText(CharSequence charSequence) {
        this.f143465d.setText(charSequence);
    }

    public NearPoiHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = View.inflate(context, R.layout.c5u, this);
        this.f143465d = (TextView) viewInflate.findViewById(R.id.i16);
    }
}
