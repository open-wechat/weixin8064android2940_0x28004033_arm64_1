package com.tencent.mm.plugin.scanner.ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes13.dex */
public class k extends Preference {
    public View K;
    public TextView L;
    public TextView M;
    public TextView N;
    public boolean P;
    public boolean Q;
    public Boolean R;
    public String S;
    public final Context T;
    public View.OnTouchListener U;
    public ViewTreeObserver.OnGlobalLayoutListener V;
    public j W;

    public k(Activity activity) {
        super(activity);
        this.P = false;
        this.Q = false;
        this.G = R.layout.f45312c03;
        this.T = activity;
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
        if (this.L == null) {
            this.L = (TextView) view.findViewById(android.R.id.title);
        }
        if (this.M == null) {
            this.M = (TextView) view.findViewById(android.R.id.summary);
        }
        if (this.N == null) {
            this.N = (TextView) view.findViewById(R.id.jqf);
        }
        if (this.U == null) {
            h hVar = new h(this);
            this.U = hVar;
            this.N.setOnTouchListener(hVar);
        }
        j jVar = this.W;
        if (jVar != null) {
            String str = this.f186190q;
            Boolean bool = (str == null || str.length() <= 0) ? null : (Boolean) ((s0) jVar).f150283a.B.get(str);
            this.R = bool;
            if (bool == null) {
                this.N.setVisibility(8);
                this.M.setMaxLines(6);
            } else if (bool.booleanValue()) {
                this.N.setVisibility(8);
                this.M.setMaxLines(2000);
            } else {
                this.N.setVisibility(0);
                this.M.setMaxLines(5);
            }
        } else {
            this.N.setVisibility(8);
            this.M.setMaxLines(6);
        }
        if (this.V == null) {
            this.V = new i(this);
            this.M.getViewTreeObserver().addOnGlobalLayoutListener(this.V);
        }
        if (x8.K0(this.S)) {
            this.L.setVisibility(8);
        } else {
            this.L.setText(this.S);
            this.L.setVisibility(0);
        }
    }
}
