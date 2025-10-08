package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class IconWidgetPreference extends Preference {
    public ImageView K;
    public final int L;
    public Bitmap M;

    public IconWidgetPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.l2u);
        this.K = imageView;
        if (imageView != null) {
            imageView.setVisibility(8);
            int i16 = this.L;
            if (i16 != -1) {
                this.K.setImageResource(i16);
                this.K.setVisibility(0);
                return;
            }
            Bitmap bitmap = this.M;
            if (bitmap != null) {
                this.K.setImageBitmap(bitmap);
                this.K.setVisibility(0);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.c18, viewGroup2);
        return viewG;
    }

    public IconWidgetPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconWidgetPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = null;
        this.L = -1;
        this.M = null;
        this.G = R.layout.byv;
        this.H = 0;
    }
}
