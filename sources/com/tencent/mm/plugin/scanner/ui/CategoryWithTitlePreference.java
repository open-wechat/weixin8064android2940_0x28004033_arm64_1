package com.tencent.mm.plugin.scanner.ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.Objects;

/* loaded from: classes9.dex */
public final class CategoryWithTitlePreference extends Preference implements s20.e {
    public final Context K;
    public TextView L;
    public ImageView M;
    public String N;
    public final int P;
    public final int Q;

    public CategoryWithTitlePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        TextView textView;
        super.F(view);
        this.L = (TextView) view.findViewById(R.id.title);
        ImageView imageView = (ImageView) view.findViewById(com.tencent.mm.R.id.h5n);
        this.M = imageView;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        float f16 = this.P / 2;
        Context context = this.K;
        layoutParams.width = com.tencent.mm.sdk.platformtools.j.d(context, f16);
        layoutParams.height = com.tencent.mm.sdk.platformtools.j.d(context, this.Q / 2);
        this.M.setLayoutParams(layoutParams);
        String str = this.N;
        if (str != null && str.length() > 0 && (textView = this.L) != null) {
            textView.setVisibility(0);
            this.L.setText(this.N);
            Objects.toString(this.L.getText());
        }
        if (x8.K0(null)) {
            return;
        }
        go3.j3 j3Var = new go3.j3(null);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD = yy0.w0.d(j3Var);
        if (bitmapD == null || bitmapD.isRecycled()) {
            return;
        }
        this.M.setImageBitmap(bitmapD);
        this.M.setVisibility(0);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(str) || !str.equals(null) || bitmap == null || bitmap.isRecycled() || this.M == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new d(this, bitmap));
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void R(int i16) {
        if (this.L != null) {
            Context context = this.K;
            if (context != null) {
                this.N = context.getString(i16);
            }
            if (x8.K0(this.N)) {
                this.L.setVisibility(8);
            } else {
                this.L.setVisibility(0);
                this.L.setText(this.N);
            }
        }
        super.R(i16);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void S(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() <= 0) {
            TextView textView = this.L;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            this.N = charSequence.toString();
            TextView textView2 = this.L;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.L.setText(charSequence);
                Objects.toString(this.L.getText());
            }
        }
        super.S(charSequence);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public CharSequence z() {
        return this.N;
    }

    public CategoryWithTitlePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = "";
        this.P = 34;
        this.Q = 34;
        this.G = com.tencent.mm.R.layout.f45304bz0;
        this.K = context;
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
    }
}
