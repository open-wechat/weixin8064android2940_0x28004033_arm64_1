package com.tencent.mm.plugin.wallet_core.ui.cashier;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.h2;
import dq2.f;
import dq2.o;
import i14.n;
import rg0.j1;
import vf4.k0;
import vf4.l0;
import vf4.m0;
import vf4.p0;
import vf4.q0;
import vf4.r0;

/* loaded from: classes10.dex */
public class WcPayCashierFingerprintDialog extends h2 implements x {

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f170190d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f170191e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f170192f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f170193g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f170194h;

    /* renamed from: i, reason: collision with root package name */
    public q0 f170195i;

    /* renamed from: m, reason: collision with root package name */
    public r0 f170196m;

    public WcPayCashierFingerprintDialog(Context context) {
        super(context, R.style.f50314wd);
        d();
    }

    public final void d() {
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.f45624d94, null);
        this.f170190d = viewGroup;
        this.f170191e = (ImageView) viewGroup.findViewById(R.id.ppc);
        this.f170192f = (TextView) this.f170190d.findViewById(R.id.ppd);
        this.f170193g = (ImageView) this.f170190d.findViewById(R.id.ppf);
        this.f170194h = (TextView) this.f170190d.findViewById(R.id.ppe);
        this.f170191e.setOnClickListener(new m0(this));
        setContentView(this.f170190d);
        setCanceledOnTouchOutside(false);
        this.f170195i = new q0(this);
        setOnCancelListener(new k0(this));
        setOnDismissListener(new l0(this));
    }

    public void e() {
        this.f170193g.setImageDrawable(gk.e(getContext(), R.raw.icons_outlined_pay_fingerprint_android, getContext().getResources().getColor(R.color.FG_2)));
        this.f170194h.setTextColor(getContext().getResources().getColor(R.color.t_));
    }

    @androidx.lifecycle.l0(m.ON_DESTROY)
    public void onActivityDestroy() {
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "activity destroy", null);
        q0 q0Var = this.f170195i;
        if (q0Var != null) {
            m2.j("MicroMsg.WcPayCashierFingerprintDialog", "release fingerprint", null);
            q0Var.f381457c.cancel();
            qd5.m.c().b();
            q0Var.f381457c = null;
            this.f170195i = null;
        }
        this.f170191e = null;
        this.f170196m = null;
    }

    @androidx.lifecycle.l0(m.ON_PAUSE)
    public void onActivityPause() {
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "activity paused, release and dismiss", null);
        cancel();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q0 q0Var = this.f170195i;
        q0Var.getClass();
        m2.j("MicroMsg.WcPayCashierFingerprintDialog", "req fingerprint auth 2", null);
        n.b();
        g0.INSTANCE.y(1104, 38);
        o oVar = (o) j1.s(o.class);
        f fVar = new f(q0Var.f381456b, 1);
        fVar.f215477c = q0Var.f381455a;
        oVar.S4(a3.f181960a, fVar, new p0(q0Var));
    }

    public WcPayCashierFingerprintDialog(Context context, int i16) {
        super(context, R.style.f50314wd);
        d();
    }
}
