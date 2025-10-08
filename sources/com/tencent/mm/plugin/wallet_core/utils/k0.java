package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dl.jx;
import wq4.cq3;
import wq4.kt3;

/* loaded from: classes10.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f170877a = false;

    /* renamed from: b, reason: collision with root package name */
    public final MMActivity f170878b;

    public k0(MMActivity mMActivity) {
        this.f170878b = mMActivity;
    }

    public static void a(k0 k0Var, kt3 kt3Var) {
        k0Var.getClass();
        if (kt3Var == null) {
            return;
        }
        int i16 = kt3Var.f403434e;
        MMActivity mMActivity = k0Var.f170878b;
        if (i16 == 3) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", kt3Var.f403435f);
            com.tencent.mm.wallet_core.ui.r1.W(mMActivity, intent);
        } else if (i16 == 4) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            String str = kt3Var.f403436g;
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str;
            jxVar.f213337b = kt3Var.f403437h;
            jxVar.f213339d = 1034;
            jxVar.f213338c = 0;
            startAppBrandUIFromOuterEvent.e();
        }
        if (k0Var.f170877a) {
            mMActivity.finish();
        }
    }

    public static boolean d(n nVar) {
        return (nVar == null || nVar.f170912d == 0) ? false : true;
    }

    public static boolean e(cq3 cq3Var) {
        return (cq3Var == null || cq3Var.f396668g == 0) ? false : true;
    }

    public void b(n nVar, j0 j0Var) {
        if (nVar.f170913e != 2) {
            int i16 = nVar.f170912d;
            if (i16 == 1) {
                tw4.e1.D(this.f170878b, nVar.f170909a, "", nVar.f170910b.f403433d, false, new b0(this, j0Var, nVar));
                return;
            } else {
                if (i16 == 2) {
                    tw4.e1.B(this.f170878b, nVar.f170909a, "", nVar.f170911c.f403433d, nVar.f170910b.f403433d, false, new c0(this, j0Var, nVar), new d0(this, j0Var, nVar));
                    return;
                }
                return;
            }
        }
        int i17 = nVar.f170915g;
        boolean z16 = (i17 == 2 || i17 == 3) || !x8.K0(nVar.f170914f);
        MMActivity mMActivity = this.f170878b;
        o3 o3Var = z16 ? new o3(mMActivity, 1, 3, false) : new o3(mMActivity, 1, 0, false);
        int i18 = nVar.f170912d;
        if (i18 == 1) {
            o3Var.w(nVar.f170910b.f403433d);
            o3Var.F = new e0(this, j0Var, nVar, o3Var);
            oj.p0(o3Var.f198552x.getPaint());
        } else if (i18 == 2) {
            o3Var.m(nVar.f170910b.f403433d, nVar.f170911c.f403433d);
            f0 f0Var = new f0(this, j0Var, nVar, o3Var);
            g0 g0Var = new g0(this, j0Var, nVar, o3Var);
            o3Var.D = f0Var;
            o3Var.E = g0Var;
            oj.p0(o3Var.f198548t.getPaint());
            oj.p0(o3Var.f198549u.getPaint());
        }
        View viewInflate = View.inflate(mMActivity, R.layout.cec, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gwd);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(nVar.f170914f);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.gw7);
        weImageView.setOnClickListener(new h0(this, o3Var));
        int i19 = nVar.f170915g;
        if (i19 == 2) {
            weImageView.setImageResource(R.raw.icons_outlined_close);
        } else if (i19 == 3) {
            weImageView.setImageResource(R.raw.icons_outlined_back);
        } else {
            weImageView.setVisibility(8);
        }
        View viewInflate2 = View.inflate(mMActivity, R.layout.ceb, null);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.gw8);
        oj.o0(textView2.getPaint(), 0.8f);
        textView2.setText(nVar.f170909a);
        if (z16) {
            o3Var.r(viewInflate);
        } else {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView2.getLayoutParams();
            layoutParams.topMargin = is4.a.b(mMActivity, 40);
            textView.setLayoutParams(layoutParams);
        }
        o3Var.j(viewInflate2);
        o3Var.A();
    }

    public void c(cq3 cq3Var, j0 j0Var) {
        b(n.b(cq3Var), j0Var);
    }
}
