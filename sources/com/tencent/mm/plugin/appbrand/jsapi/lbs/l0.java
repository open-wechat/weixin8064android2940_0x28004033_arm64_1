package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f76646d;

    public l0(m0 m0Var) {
        this.f76646d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f76646d;
        r0 r0Var = m0Var.f76649f;
        t8 t8Var = m0Var.f76647d;
        double d16 = r0Var.f76666i;
        double d17 = r0Var.f76667m;
        if (r0Var.f76673s) {
            m2.j("MicroMsg.JsApiOpenMapApp", "showing location list", null);
            return;
        }
        r0Var.f76673s = true;
        i1 i1Var = new i1(t8Var.getF139119d(), 1, true);
        i1Var.f198461i = new n0(r0Var, t8Var, d16, d17);
        i1Var.f198469q = new o0(r0Var, t8Var, i1Var);
        View viewInflate = LayoutInflater.from(t8Var.getF139119d()).inflate(R.layout.f44152fm, (ViewGroup) null, false);
        ((ImageView) viewInflate.findViewById(R.id.bzf)).setOnClickListener(new p0(r0Var, i1Var));
        ((TextView) viewInflate.findViewById(R.id.iny)).setText(t8Var.p0().getString(R.string.f46183o0, r0Var.f76670p.f135918h));
        i1Var.r(viewInflate, false);
        i1Var.e(true);
        i1Var.f198453d = new q0(r0Var, i1Var);
        i1Var.u();
    }
}
