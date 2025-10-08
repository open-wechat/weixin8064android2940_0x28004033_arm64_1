package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class MallProductSelectAmountView extends LinearLayout {

    /* renamed from: d */
    public TextView f144404d;

    /* renamed from: e */
    public ImageView f144405e;

    /* renamed from: f */
    public ImageView f144406f;

    /* renamed from: g */
    public int f144407g;

    /* renamed from: h */
    public int f144408h;

    /* renamed from: i */
    public int f144409i;

    /* renamed from: m */
    public int f144410m;

    /* renamed from: n */
    public k0 f144411n;

    public MallProductSelectAmountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f144404d = null;
        this.f144405e = null;
        this.f144406f = null;
        this.f144407g = Integer.MAX_VALUE;
        this.f144408h = 1;
        this.f144409i = 1;
        this.f144410m = 1;
        this.f144411n = null;
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.cag, (ViewGroup) this, true);
        this.f144404d = (TextView) viewInflate.findViewById(R.id.j_v);
        this.f144405e = (ImageView) viewInflate.findViewById(R.id.j_u);
        this.f144406f = (ImageView) viewInflate.findViewById(R.id.ja0);
        this.f144404d.setText("" + this.f144410m);
        this.f144405e.setOnClickListener(new i0(this));
        this.f144406f.setOnClickListener(new j0(this));
    }

    public final boolean a() {
        int i16 = this.f144410m;
        int i17 = this.f144407g;
        if (i16 > i17) {
            this.f144410m = i17;
            k0 k0Var = this.f144411n;
            if (k0Var != null) {
                ((n0) k0Var).a(i17);
            }
            k0 k0Var2 = this.f144411n;
            if (k0Var2 != null) {
                ((n0) k0Var2).b(this.f144410m, this.f144408h);
            }
            this.f144404d.setText("" + this.f144410m);
            return false;
        }
        int i18 = this.f144409i;
        if (i16 > i18) {
            this.f144406f.setEnabled(true);
        } else {
            if (i16 != i18) {
                this.f144406f.setEnabled(false);
                int i19 = this.f144409i;
                this.f144410m = i19;
                k0 k0Var3 = this.f144411n;
                if (k0Var3 != null) {
                    ((n0) k0Var3).a(i19);
                }
                k0 k0Var4 = this.f144411n;
                if (k0Var4 != null) {
                    ((n0) k0Var4).b(this.f144410m, 2);
                }
                this.f144404d.setText("" + this.f144410m);
                return false;
            }
            this.f144406f.setEnabled(false);
        }
        return true;
    }

    public void setAddEnable(boolean z16) {
        this.f144405e.setEnabled(z16);
    }

    public void setAmount(int i16) {
        this.f144410m = i16;
        if (a()) {
            this.f144404d.setText("" + this.f144410m);
            k0 k0Var = this.f144411n;
            if (k0Var != null) {
                ((n0) k0Var).a(this.f144410m);
            }
        }
    }

    public void setMinAmount(int i16) {
        this.f144409i = i16;
        a();
    }

    public void setOnAmountChangeListener(k0 k0Var) {
        this.f144411n = k0Var;
    }

    public void setRemoveEnable(boolean z16) {
        this.f144406f.setEnabled(z16);
    }
}
