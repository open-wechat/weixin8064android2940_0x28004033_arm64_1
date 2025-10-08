package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class AppBrandActionSingleHeaderView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f81291d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f81292e;

    public AppBrandActionSingleHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.f44229i3, this);
        this.f81291d = (ImageView) findViewById(R.id.a2g);
        this.f81292e = (TextView) findViewById(R.id.a2h);
    }

    public ImageView getImageView() {
        return this.f81291d;
    }

    public void setImageDrawable(Drawable drawable) {
        this.f81291d.setImageDrawable(drawable);
    }

    public void setImageResource(int i16) {
        this.f81291d.setImageResource(i16);
    }

    public void setTextViewText(String str) {
        this.f81292e.setText(str);
    }

    public void setTextViewTextColor(int i16) {
        this.f81292e.setTextColor(i16);
    }

    public AppBrandActionSingleHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
