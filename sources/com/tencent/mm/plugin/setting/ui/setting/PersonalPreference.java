package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class PersonalPreference extends Preference {
    public ImageView K;
    public int L;
    public String M;

    public PersonalPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = null;
        this.L = -1;
        this.M = null;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        if (this.K == null) {
            this.K = (ImageView) view.findViewById(R.id.h9o);
        }
        int i16 = this.L;
        if (i16 > 0) {
            this.K.setImageResource(i16);
        } else if (this.M != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.K, this.M);
        }
        this.K.setOnClickListener(null);
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.bzr, viewGroup2);
        return viewG;
    }

    public PersonalPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = null;
        this.L = -1;
        this.M = null;
        this.G = R.layout.byv;
        this.H = R.layout.f45315c10;
    }
}
