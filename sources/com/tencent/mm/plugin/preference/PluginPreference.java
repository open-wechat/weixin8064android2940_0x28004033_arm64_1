package com.tencent.mm.plugin.preference;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import is4.a;
import r53.i3;
import rg0.j1;
import rt.a0;
import rt.e0;
import rt.z;

/* loaded from: classes7.dex */
public class PluginPreference extends Preference implements e0 {
    public String K;
    public String L;
    public String M;
    public int N;
    public int P;
    public boolean Q;
    public ImageView R;
    public float S;
    public final MMActivity T;
    public TextView U;

    public PluginPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.R = (ImageView) view.findViewById(R.id.h9o);
        TextView textView = (TextView) view.findViewById(R.id.o58);
        this.U = textView;
        if (textView != null) {
            textView.setVisibility(this.P);
            this.U.setText(this.M);
            int i16 = this.N;
            if (i16 != -1) {
                this.U.setBackgroundDrawable(a.i(this.T, i16));
            }
        }
        TextView textView2 = (TextView) view.findViewById(R.id.k7m);
        if (textView2 != null) {
            textView2.setVisibility(this.Q ? 0 : 8);
        }
        W();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzs, viewGroup2);
        return viewG;
    }

    public boolean T(String str) {
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            m2.e("MicroMsg.PluginPreference", "plugin do not exist", null);
            return false;
        }
        this.K = d3VarN.h1();
        this.L = d3VarN.k2();
        J("settings_plugins_list_#" + this.K);
        return true;
    }

    @Override // rt.e0
    public void U(String str) {
        String str2 = this.K;
        if (str2 == null || !str2.equals(str)) {
            return;
        }
        new q3(Looper.getMainLooper()).post(new ve3.a(this));
    }

    public boolean V(String str, String str2) {
        this.K = str;
        this.L = str2;
        J("settings_plugins_list_#" + this.K);
        return true;
    }

    public final void W() {
        if (this.R != null) {
            if (this.K.equals("newsapp")) {
                this.R.setImageResource(R.raw.default_readerapp_plugin);
            } else {
                ((w) ((z) n0.c(z.class))).aa(this.R, this.K);
            }
            this.R.setAlpha(this.S);
        }
    }

    public PluginPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = "";
        this.N = -1;
        this.P = 8;
        this.Q = false;
        this.R = null;
        this.S = 1.0f;
        this.T = (MMActivity) context;
        this.G = R.layout.byv;
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().a(this);
    }
}
