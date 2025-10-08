package com.tencent.mm.plugin.wallet.ui;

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
import com.tencent.mm.plugin.wxpay.j;

/* loaded from: classes.dex */
public class WalletItemView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f169114d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f169115e;

    /* renamed from: f, reason: collision with root package name */
    public String f169116f;

    /* renamed from: g, reason: collision with root package name */
    public String f169117g;

    public WalletItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f178369h, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            this.f169116f = context.getString(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId2 != 0) {
            this.f169117g = context.getString(resourceId2);
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(0, 1);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d6x, (ViewGroup) this, true);
        this.f169114d = (TextView) viewInflate.findViewById(R.id.odf);
        this.f169115e = (TextView) viewInflate.findViewById(R.id.nsf);
        TextView textView = this.f169114d;
        if (textView != null) {
            textView.setText(this.f169116f);
        }
        TextView textView2 = this.f169115e;
        if (textView2 != null) {
            textView2.setText(this.f169117g);
            this.f169115e.setLines(i17);
        }
    }

    public Object getData() {
        return null;
    }

    public int getType() {
        return 0;
    }

    public void setSummary(String str) {
        this.f169117g = str;
        this.f169115e.setText(str);
    }

    public void setTitle(String str) {
        this.f169116f = str;
        this.f169114d.setText(str);
    }

    public void setSummary(Spanned spanned) {
        String string = spanned.toString();
        this.f169117g = string;
        this.f169115e.setText(string);
    }

    public WalletItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
