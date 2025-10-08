package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import ht4.x0;
import ht4.y0;
import nt0.n8;
import pg3.a;
import pg3.g;
import rt.a0;
import rt.e0;
import vj.o;

/* loaded from: classes7.dex */
public class BizInfoHeaderPreference extends Preference implements e0, x0 {
    public ImageView K;
    public ImageView L;
    public View M;
    public TextView N;
    public TextView P;
    public d3 Q;
    public String R;
    public o S;
    public boolean T;
    public final MMActivity U;
    public final a V;
    public final g W;

    public BizInfoHeaderPreference(Context context) {
        super(context);
        this.T = false;
        this.V = new a(this);
        this.W = new g(this);
        this.U = (MMActivity) context;
        this.T = false;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        this.N = (TextView) view.findViewById(R.id.cdf);
        this.P = (TextView) view.findViewById(R.id.ce4);
        this.L = (ImageView) view.findViewById(R.id.ak2);
        this.K = (ImageView) view.findViewById(R.id.cav);
        this.M = view.findViewById(R.id.caw);
        this.T = true;
        T();
        super.F(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T() {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.BizInfoHeaderPreference.T():void");
    }

    @Override // rt.e0
    public void U(String str) {
        if (!(this.T && this.Q != null)) {
            m2.e("MicroMsg.BizInfoHeaderPreference", "initView : bindView = " + this.T + "contact = " + this.Q, null);
            return;
        }
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            m2.e("MicroMsg.BizInfoHeaderPreference", "notifyChanged: user = " + str, null);
        } else if (str.equals(this.Q.h1())) {
            T();
        }
    }

    public void V(d3 d3Var, String str, o oVar) {
        this.R = str;
        this.S = oVar;
        W();
        ((y0) n8.b().r()).a(this.W);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().f66469a.a(this.V, Looper.getMainLooper());
        this.Q = d3Var;
        String strH1 = d3Var.h1();
        boolean z16 = x8.f182599a;
        if (strH1 == null) {
            strH1 = "";
        }
        nh5.a.g("initView: contact username is null", strH1.length() > 0);
        T();
    }

    public void W() {
        ((y0) n8.b().r()).e(this.W);
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.da().f66469a.j(this.V);
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        d3 d3Var;
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        if (!(this.T && this.Q != null)) {
            m2.e("MicroMsg.BizInfoHeaderPreference", "initView : bindView = " + this.T + "contact = " + this.Q, null);
            return;
        }
        String str = (String) obj;
        boolean z16 = x8.f182599a;
        if (str.length() > 0 && (d3Var = this.Q) != null && d3Var.h1().equals(str)) {
            this.Q = ((o3) n8.b().r()).n(str, true);
        }
    }

    public BizInfoHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.T = false;
        this.V = new a(this);
        this.W = new g(this);
        this.U = (MMActivity) context;
        this.T = false;
    }

    public BizInfoHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.T = false;
        this.V = new a(this);
        this.W = new g(this);
        this.U = (MMActivity) context;
        this.T = false;
    }
}
