package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class MusicPreference extends Preference {
    public View K;
    public ImageButton L;
    public boolean M;
    public View.OnClickListener N;
    public String P;
    public String Q;
    public String R;
    public p S;

    public MusicPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View B(View view, ViewGroup viewGroup) {
        if (this.K == null) {
            this.K = G(viewGroup);
        }
        F(this.K);
        return this.K;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.N == null) {
            this.N = new o(this);
        }
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.l2t);
        this.L = imageButton;
        imageButton.setOnClickListener(this.N);
        if (this.M) {
            this.L.setImageResource(R.drawable.auy);
        } else {
            this.L.setImageResource(R.drawable.auw);
        }
    }

    public void T(boolean z16) {
        this.M = z16;
        ImageButton imageButton = this.L;
        if (imageButton != null) {
            if (z16) {
                imageButton.setImageResource(R.drawable.auy);
            } else {
                imageButton.setImageResource(R.drawable.auw);
            }
        }
    }

    public MusicPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = null;
        this.L = null;
        this.P = "";
        this.Q = "";
        this.R = "";
        this.G = R.layout.c0p;
    }
}
