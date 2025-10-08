package com.tencent.mm.plugin.nearby.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class CleanLocationHeaderView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f143254d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f143255e;

    public CleanLocationHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = View.inflate(context, R.layout.c5z, this);
        TextView textView = (TextView) viewInflate.findViewById(R.id.k5z);
        this.f143254d = textView;
        textView.setSingleLine(false);
        this.f143255e = (ImageView) viewInflate.findViewById(R.id.k5f);
        this.f143254d.setText(R.string.b8t);
        this.f143255e.setImageResource(R.raw.peoplenearby_icon);
    }

    public CleanLocationHeaderView(Context context) {
        super(context);
        a(context);
    }
}
