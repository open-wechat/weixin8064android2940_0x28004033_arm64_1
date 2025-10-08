package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class MallProductItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f144396d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f144397e;

    /* renamed from: f, reason: collision with root package name */
    public String f144398f;

    /* renamed from: g, reason: collision with root package name */
    public String f144399g;

    public MallProductItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.tencent.mm.plugin.wxpay.j.f178366e, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            this.f144398f = context.getString(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId2 != 0) {
            this.f144399g = context.getString(resourceId2);
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cad, (ViewGroup) this, true);
        this.f144396d = (TextView) viewInflate.findViewById(R.id.odf);
        this.f144397e = (TextView) viewInflate.findViewById(R.id.nsf);
        this.f144396d.setText(this.f144398f);
        this.f144397e.setText(this.f144399g);
        this.f144397e.setLines(i17);
    }

    public Object getData() {
        return null;
    }

    public int getType() {
        return 0;
    }

    public void setSummary(String str) {
        this.f144399g = str;
        this.f144397e.setText(str);
    }

    public void setTitle(String str) {
        this.f144398f = str;
        this.f144396d.setText(str);
    }

    public void setSummary(Spanned spanned) {
        String string = spanned.toString();
        this.f144399g = string;
        this.f144397e.setText(string);
    }

    public MallProductItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
