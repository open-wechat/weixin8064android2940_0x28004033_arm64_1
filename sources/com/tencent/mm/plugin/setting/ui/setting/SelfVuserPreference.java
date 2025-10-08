package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.Objects;

/* loaded from: classes.dex */
public class SelfVuserPreference extends Preference {
    public Drawable K;
    public String L;

    public SelfVuserPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        if (imageView != null) {
            imageView.setImageDrawable(this.K);
            Objects.toString(this.K);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                imageView.setContentDescription(null);
            }
        }
        TextView textView = (TextView) view.findViewById(R.id.o57);
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(this.L);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.c0x, viewGroup2);
        return viewG;
    }

    public SelfVuserPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SelfVuserPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
    }
}
