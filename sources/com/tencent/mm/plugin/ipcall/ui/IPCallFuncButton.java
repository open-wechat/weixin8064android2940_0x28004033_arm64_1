package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class IPCallFuncButton extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f134150d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f134151e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f134152f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f134153g;

    /* renamed from: h, reason: collision with root package name */
    public Drawable f134154h;

    /* renamed from: i, reason: collision with root package name */
    public String f134155i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f134156m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f134157n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f134158o;

    /* renamed from: p, reason: collision with root package name */
    public i2 f134159p;

    /* renamed from: q, reason: collision with root package name */
    public final View.OnTouchListener f134160q;

    public IPCallFuncButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f134157n = false;
        this.f134158o = true;
        h2 h2Var = new h2(this);
        this.f134160q = h2Var;
        LayoutInflater.from(getContext()).inflate(R.layout.bls, this);
        this.f134150d = (ImageView) findViewById(R.id.b2z);
        this.f134151e = (TextView) findViewById(R.id.o3b);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, yi.t.f437018d, 0, 0);
        this.f134152f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f134153g = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f134156m = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f134154h = typedArrayObtainStyledAttributes.getDrawable(1);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f134155i = getContext().getString(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (x8.K0(this.f134155i)) {
            this.f134151e.setVisibility(8);
        } else {
            this.f134151e.setText(this.f134155i);
        }
        Drawable drawable = this.f134152f;
        if (drawable != null) {
            this.f134150d.setImageDrawable(drawable);
        }
        this.f134150d.setClickable(true);
        this.f134150d.setOnTouchListener(h2Var);
    }

    public boolean a() {
        if (this.f134156m) {
            return this.f134157n;
        }
        return false;
    }

    public String getFuncText() {
        return this.f134155i;
    }

    public void setCheckBoxMode(boolean z16) {
        if (this.f134156m != z16) {
            this.f134156m = z16;
            this.f134157n = false;
            Drawable drawable = this.f134152f;
            if (drawable != null) {
                this.f134150d.setImageDrawable(drawable);
            }
        }
    }

    public void setChecked(boolean z16) {
        if (z16 == this.f134157n || !this.f134156m) {
            return;
        }
        this.f134157n = z16;
        if (z16) {
            this.f134150d.setImageDrawable(this.f134153g);
        } else {
            this.f134150d.setImageDrawable(this.f134152f);
        }
    }

    public void setClickCallback(i2 i2Var) {
        this.f134159p = i2Var;
    }

    public void setEnable(boolean z16) {
        Drawable drawable;
        if (z16 != this.f134158o) {
            this.f134158o = z16;
            if (z16 || (drawable = this.f134154h) == null) {
                this.f134150d.setImageDrawable(this.f134152f);
            } else {
                this.f134150d.setImageDrawable(drawable);
            }
            this.f134157n = false;
        }
    }

    public void setFuncText(String str) {
        this.f134155i = str;
        this.f134151e.setText(str);
    }
}
