package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ImagePreference extends Preference {
    public ImageView K;
    public final l L;

    public ImagePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        this.K = imageView;
        l lVar = this.L;
        if (imageView == null) {
            lVar.getClass();
        } else if (lVar.f186249a != -1) {
            imageView.setImageDrawable(is4.a.i(imageView.getContext(), lVar.f186249a));
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.chj);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.c0b, viewGroup2);
        return viewG;
    }

    public ImagePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = null;
        l lVar = new l();
        this.L = lVar;
        this.G = R.layout.c0b;
        this.H = R.layout.f45315c10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261580j);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId > 0) {
            lVar.f186249a = resourceId;
            ImageView imageView = this.K;
            if (imageView != null && resourceId != -1) {
                imageView.setImageDrawable(is4.a.i(imageView.getContext(), lVar.f186249a));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
