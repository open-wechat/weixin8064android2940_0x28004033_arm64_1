package com.tencent.mm.plugin.account.security.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import bv4.n0;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.ic;
import d01.h;
import d01.k;
import g01.a0;
import g01.b0;
import g01.v;
import g01.z;
import rg0.j1;
import ur.d;
import vn.w0;
import vr.v1;

/* loaded from: classes10.dex */
public class SafeDeviceListPreference extends Preference implements u0 {
    public final Context K;
    public h L;
    public int M;
    public ProgressDialog N;
    public boolean P;
    public Button Q;
    public TextView R;
    public a0 S;
    public b0 T;

    public SafeDeviceListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.P = true;
        this.Q = (Button) view.findViewById(R.id.csc);
        this.R = (TextView) view.findViewById(R.id.h0_);
        T();
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.K.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            layoutInflater.inflate(R.layout.c06, viewGroup2);
        }
        return viewG;
    }

    public final void T() {
        if (this.P) {
            if (this.R == null || !vc5.h.f380943a.a(this.L.field_uid, w0.k(), "SafeDeviceListPreference", false)) {
                this.R.setVisibility(8);
            } else {
                this.R.setVisibility(0);
                this.R.setText(R.string.is9);
            }
            int i16 = this.M;
            if (i16 == -2) {
                this.H = 0;
                M(0);
            } else {
                if (i16 != 1) {
                    this.H = 0;
                    M(0);
                    return;
                }
                this.H = R.layout.a3p;
                Button button = this.Q;
                if (button != null) {
                    button.setOnClickListener(new z(this));
                }
                M(8);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.d().s(362, this);
        ProgressDialog progressDialog = this.N;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.N.dismiss();
            this.N = null;
        }
        if (i17 == 0 && i17 == 0) {
            k.aa().delete(this.L, new String[0]);
            b0 b0Var = this.T;
            if (b0Var != null) {
                String str2 = this.f186190q;
                MySafeDeviceListUI mySafeDeviceListUI = ((v) b0Var).f234552a;
                ((h0) mySafeDeviceListUI.f68966e).w(str2);
                mySafeDeviceListUI.f68977s.sendEmptyMessage(0);
                mySafeDeviceListUI.addTextOptionMenu(0, mySafeDeviceListUI.getString(R.string.i7q), mySafeDeviceListUI.f68976r);
                mySafeDeviceListUI.f68967f = ~mySafeDeviceListUI.f68967f;
                mySafeDeviceListUI.N6();
                return;
            }
            return;
        }
        ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
        Context context = this.K;
        if (ic.a(context, i16, i17, str, 4)) {
            return;
        }
        a.makeText(context, context.getString(R.string.i7j, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        if (this.S != null) {
            m2.e("MicroMsg.MySafeDeviceListUI", "delete safedevice failed" + this.L.field_uid, null);
        }
    }

    public SafeDeviceListPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.M = -2;
        this.P = false;
        this.K = context;
    }
}
