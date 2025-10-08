package com.tencent.mm.chatroom.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes.dex */
public class RoomCardPreference extends Preference {
    public TextView K;
    public CharSequence L;
    public CharSequence M;
    public LinearLayout N;
    public View P;
    public boolean Q;

    public RoomCardPreference(Context context) {
        super(context);
        this.Q = false;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.cgi).findViewById(R.id.oct);
        if (this.N == null) {
            this.N = (LinearLayout) viewGroup.getChildAt(1);
        }
        if (this.K == null) {
            this.K = (TextView) viewGroup.findViewById(R.id.f42975m71);
        }
        if (this.Q) {
            this.N.setVisibility(0);
            this.K.setVisibility(0);
        } else {
            this.N.setVisibility(8);
            this.K.setVisibility(8);
        }
        CharSequence charSequence = this.M;
        if (charSequence != null) {
            this.K.setText(charSequence);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.P == null) {
            View viewG = super.G(viewGroup);
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            View.inflate(this.f186180d, R.layout.c0u, viewGroup2);
            this.P = viewG;
        }
        return this.P;
    }

    public RoomCardPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Q = false;
    }

    public RoomCardPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q = false;
        this.G = R.layout.byv;
    }
}
