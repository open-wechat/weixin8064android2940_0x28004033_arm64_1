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
public class AppBrandActionMultipleHeaderView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f81289d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f81290e;

    public AppBrandActionMultipleHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.f44228i2, this);
        this.f81289d = (ImageView) findViewById(R.id.a2a);
        this.f81290e = (TextView) findViewById(R.id.a2b);
    }

    public String getH5Url() {
        return null;
    }

    public ImageView getImageView() {
        return this.f81289d;
    }

    public String getPath() {
        return null;
    }

    public int getType() {
        return 0;
    }

    public String getUsername() {
        return null;
    }

    public void setImageDrawable(Drawable drawable) {
        this.f81289d.setImageDrawable(drawable);
    }

    public void setImageResource(int i16) {
        this.f81289d.setImageResource(i16);
    }

    public void setTextViewText(String str) {
        this.f81290e.setText(str);
    }

    public void setTextViewTextColor(int i16) {
        this.f81290e.setTextColor(i16);
    }

    public AppBrandActionMultipleHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context);
    }
}
