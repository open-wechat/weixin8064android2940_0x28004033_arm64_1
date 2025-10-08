package com.tencent.mm.plugin.profile.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import dl.x00;
import ht4.o0;
import ht4.t0;
import ht4.u0;
import nt0.n8;
import yf3.a8;
import yf3.a9;
import yf3.b8;

/* loaded from: classes7.dex */
public class NormalUserFooterPreference extends Preference implements o0 {
    public boolean A1;
    public int B1;
    public final MMActivity C1;
    public String D1;
    public final t0 E1;
    public d3 K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public boolean Q;
    public long R;
    public String S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public a9 Z;

    /* renamed from: l1, reason: collision with root package name */
    public Button f144963l1;

    /* renamed from: p0, reason: collision with root package name */
    public View f144964p0;

    /* renamed from: p1, reason: collision with root package name */
    public View f144965p1;

    /* renamed from: q1, reason: collision with root package name */
    public Button f144966q1;

    /* renamed from: r1, reason: collision with root package name */
    public View f144967r1;

    /* renamed from: s1, reason: collision with root package name */
    public Button f144968s1;

    /* renamed from: t1, reason: collision with root package name */
    public Button f144969t1;

    /* renamed from: u1, reason: collision with root package name */
    public Button f144970u1;

    /* renamed from: v1, reason: collision with root package name */
    public Button f144971v1;

    /* renamed from: w1, reason: collision with root package name */
    public Button f144972w1;

    /* renamed from: x0, reason: collision with root package name */
    public Button f144973x0;

    /* renamed from: x1, reason: collision with root package name */
    public Button f144974x1;

    /* renamed from: y0, reason: collision with root package name */
    public Button f144975y0;

    /* renamed from: y1, reason: collision with root package name */
    public Button f144976y1;

    /* renamed from: z1, reason: collision with root package name */
    public TextView f144977z1;

    public NormalUserFooterPreference(Context context) {
        super(context);
        this.P = false;
        this.R = 0L;
        this.S = "";
        this.T = "";
        this.U = false;
        this.X = false;
        this.Y = false;
        this.A1 = false;
        this.B1 = 0;
        this.D1 = null;
        this.E1 = new a8(this);
        this.C1 = (MMActivity) context;
        this.W = false;
        this.Z = null;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        Button button;
        view.toString();
        this.f144964p0 = view.findViewById(R.id.cdh);
        this.f144973x0 = (Button) view.findViewById(R.id.ce6);
        this.f144975y0 = (Button) view.findViewById(R.id.ccq);
        this.f144966q1 = (Button) view.findViewById(R.id.ce8);
        this.f144965p1 = view.findViewById(R.id.ce9);
        this.f144963l1 = (Button) view.findViewById(R.id.ce7);
        this.f144970u1 = (Button) view.findViewById(R.id.cau);
        this.f144967r1 = view.findViewById(R.id.cdn);
        this.f144968s1 = (Button) view.findViewById(R.id.cdm);
        this.f144969t1 = (Button) view.findViewById(R.id.cdo);
        this.f144971v1 = (Button) view.findViewById(R.id.cdp);
        this.f144976y1 = (Button) view.findViewById(R.id.cdd);
        this.f144972w1 = (Button) view.findViewById(R.id.ce_);
        this.f144974x1 = (Button) view.findViewById(R.id.ccm);
        this.f144977z1 = (TextView) view.findViewById(R.id.cde);
        this.W = true;
        W();
        super.F(view);
        if (!this.C1.getIntent().getBooleanExtra("Accept_NewFriend_FromOutside", false) || (button = this.f144973x0) == null) {
            return;
        }
        button.performClick();
    }

    public void T() {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 5;
        x00Var.f214528e = this.K.h1();
        x00Var.f214527d = this.C1;
        x00Var.f214529f = 4;
        voipEvent.e();
    }

    public void V() {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 5;
        x00Var.f214528e = this.K.h1();
        x00Var.f214527d = this.C1;
        x00Var.f214529f = 2;
        voipEvent.e();
    }

    public final void W() {
        if (this.W && this.K != null) {
            a9 a9Var = this.Z;
            if (a9Var != null) {
                a9Var.h();
            }
            X();
            return;
        }
        m2.s("MicroMsg.NormalUserFooterPreference", "iniView : bindView = " + this.W + " contact = " + this.K, null);
        a9 a9Var2 = this.Z;
        if (a9Var2 != null) {
            try {
                a9Var2.g();
            } catch (Throwable unused) {
            }
        }
    }

    public boolean X() {
        if (this.A1 && this.K.u2()) {
            this.f144976y1.setVisibility(0);
            return true;
        }
        this.f144976y1.setVisibility(8);
        return false;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        d3 d3Var;
        boolean z16 = x8.f182599a;
        if ((str == null ? "" : str).length() > 0 && (d3Var = this.K) != null) {
            if (str.equals(d3Var.h1()) || str.equals(this.K.Q0())) {
                this.K = ((o3) n8.b().r()).n(this.K.h1(), true);
                x3.h(new b8(this));
            }
        }
    }

    public NormalUserFooterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P = false;
        this.R = 0L;
        this.S = "";
        this.T = "";
        this.U = false;
        this.X = false;
        this.Y = false;
        this.A1 = false;
        this.B1 = 0;
        this.D1 = null;
        this.E1 = new a8(this);
        this.C1 = (MMActivity) context;
        this.W = false;
        this.Z = null;
    }

    public NormalUserFooterPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.P = false;
        this.R = 0L;
        this.S = "";
        this.T = "";
        this.U = false;
        this.X = false;
        this.Y = false;
        this.A1 = false;
        this.B1 = 0;
        this.D1 = null;
        this.E1 = new a8(this);
        this.C1 = (MMActivity) context;
        this.W = false;
        this.Z = null;
    }
}
