package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public final class HeadImgPreference extends Preference {
    public final int K;
    public ImageView L;

    public HeadImgPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.L == null) {
            this.L = (ImageView) view.findViewById(R.id.h9k);
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jlx);
        int i16 = this.K;
        if (i16 != -1) {
            linearLayout.setMinimumHeight(i16);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.bzg, viewGroup2);
        this.L = (ImageView) viewG.findViewById(R.id.h9k);
        return viewG;
    }

    public HeadImgPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = -1;
        this.G = R.layout.byv;
    }
}
