package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class ButtonPreference extends Preference {
    public View K;
    public ImageView L;
    public TextView M;
    public int N;
    public int P;
    public String Q;
    public Drawable R;
    public Context S;
    public boolean T;
    public int U;

    public ButtonPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.T = true;
        this.G = R.layout.byv;
        T(context, attributeSet);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        int i16;
        super.F(view);
        this.L = (ImageView) view.findViewById(R.id.h5n);
        this.M = (TextView) view.findViewById(R.id.o3b);
        ImageView imageView = this.L;
        if (imageView != null && this.R != null) {
            imageView.setVisibility(0);
            ImageView imageView2 = this.L;
            Drawable drawable = this.R;
            gk.f(drawable, this.N);
            imageView2.setImageDrawable(drawable);
        }
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(this.Q);
            this.M.setTextColor(this.P);
            if (this.T) {
                oj.o0(this.M.getPaint(), 0.8f);
            }
        }
        View view2 = this.K;
        if (view2 == null || (i16 = this.U) == 0) {
            return;
        }
        view2.setId(i16);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f186180d).inflate(R.layout.c_e, (ViewGroup) null);
        this.K = viewInflate;
        return viewInflate;
    }

    public final void T(Context context, AttributeSet attributeSet) {
        this.S = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s55.a.f352099a);
        this.N = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.P = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.Q = context.getString(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.R = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void V(int i16) {
        View view = this.K;
        if (view != null) {
            view.setBackground(this.S.getResources().getDrawable(i16));
        }
    }

    public void W(String str, int i16) {
        this.Q = str;
        this.P = i16;
        TextView textView = this.M;
        if (textView != null) {
            textView.setText(str);
            this.M.setTextColor(i16);
            if (this.T) {
                oj.o0(this.M.getPaint(), 0.8f);
            }
        }
    }

    public void X(boolean z16) {
        this.T = z16;
    }

    public ButtonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T = true;
        this.G = R.layout.byv;
        T(context, attributeSet);
    }
}
