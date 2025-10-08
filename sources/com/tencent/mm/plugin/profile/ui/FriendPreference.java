package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.g;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import rt.c0;
import rt.e0;

/* loaded from: classes.dex */
public class FriendPreference extends Preference implements e0 {
    public TextView K;
    public final MMActivity L;

    public FriendPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.K = (TextView) view.findViewById(R.id.ns9);
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzf, viewGroup2);
        return viewG;
    }

    @Override // rt.e0
    public void U(String str) {
        long jU;
        ((w) ((c0) n0.c(c0.class))).getClass();
        long jU2 = -1;
        if (d3.j4(str)) {
            try {
                jU = x8.U(str.split("@")[0], -1L);
            } catch (Exception unused) {
            }
        } else {
            jU = -1;
        }
        if (jU > 0 && 0 == jU) {
            ((w) ((c0) n0.c(c0.class))).getClass();
            g.a(str);
        }
        u2 u2Var = d3.F2;
        if (str != null && str.endsWith("@fb")) {
            try {
                jU2 = x8.U(str.split("@")[0], -1L);
            } catch (Exception unused2) {
            }
        }
        if (jU2 == 0) {
            ((w) ((c0) n0.c(c0.class))).getClass();
            g.a(str);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public CharSequence y() {
        return this.K.getText().toString();
    }

    public FriendPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.G = R.layout.byv;
        this.H = R.layout.f45315c10;
    }
}
